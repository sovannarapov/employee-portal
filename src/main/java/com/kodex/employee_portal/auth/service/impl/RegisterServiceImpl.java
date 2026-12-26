package com.kodex.employee_portal.auth.service.impl;

import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import com.kodex.employee_portal.auth.service.RegisterService;
import com.kodex.employee_portal.config.KeycloakProperties;
import com.kodex.employee_portal.exception.KeycloakException;
import jakarta.ws.rs.core.Response;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class RegisterServiceImpl implements RegisterService {
    private final Keycloak keycloak;
    private final KeycloakProperties keycloakProperties;

    public RegisterServiceImpl(Keycloak keycloak, KeycloakProperties keycloakProperties) {
        this.keycloak = keycloak;
        this.keycloakProperties = keycloakProperties;
    }

    @Override
    public Response registerUser(RegisterUserRequest request) {
        try {
            UsersResource usersResource = keycloak.realm(keycloakProperties.getRealm()).users();
            RolesResource rolesResource = keycloak.realm(keycloakProperties.getRealm()).roles();

            // Create user representation
            Map<String, Object> userDtoMap = new HashMap<>();
            userDtoMap.put("username", request.username());
            userDtoMap.put("email", request.email());
            userDtoMap.put("firstName", request.firstName());
            userDtoMap.put("lastName", request.lastName());
            userDtoMap.put("password", request.password());
            UserRepresentation user = createUserRepresentation(userDtoMap);

            // Create user
            Response response = usersResource.create(user);

            if (response.getStatus() == 201) {
                String userId = getUserIdFromResponse(response);
                ensureUserRoleExists(rolesResource);
                assignRole(userId, "employee");
                return response;
            } else {
                String errorMessage = response.readEntity(String.class);
                throw new KeycloakException("Failed to create user: " + errorMessage);
            }
        } catch (Exception e) {
            throw new KeycloakException("Error creating user: " + e.getMessage(), e);
        }
    }

    @Override
    public void assignRole(String userId, String roleName) {
        try {
            UsersResource usersResource = keycloak.realm(keycloakProperties.getRealm()).users();
            RolesResource rolesResource = keycloak.realm(keycloakProperties.getRealm()).roles();

            RoleRepresentation role = rolesResource.get(roleName).toRepresentation();
            usersResource.get(userId).roles().realmLevel().add(Collections.singletonList(role));
        } catch (Exception e) {
            throw new KeycloakException("Error assigning role: " + e.getMessage(), e);
        }
    }

    private UserRepresentation createUserRepresentation(Map<String, Object> userDto) {
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername((String) userDto.get("username"));
        user.setEmail((String) userDto.get("email"));
        user.setFirstName((String) userDto.get("firstName"));
        user.setLastName((String) userDto.get("lastName"));
        user.setEmailVerified(false);

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue((String) userDto.get("password"));
        credential.setTemporary(false);
        user.setCredentials(Collections.singletonList(credential));

        return user;
    }

    private String getUserIdFromResponse(Response response) {
        return response
                .getLocation()
                .getPath()
                .substring(response.getLocation().getPath().lastIndexOf('/') + 1);
    }

    private void ensureUserRoleExists(RolesResource rolesResource) {
        try {
            rolesResource.get("user").toRepresentation();
        } catch (Exception e) {
            RoleRepresentation userRole = new RoleRepresentation();
            userRole.setName("user");
            userRole.setDescription("Regular user role");
            rolesResource.create(userRole);
        }
    }
}