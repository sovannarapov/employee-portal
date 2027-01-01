package com.kodex.employee_portal.integration.keycloak;

import jakarta.ws.rs.ProcessingException;
import org.keycloak.admin.client.CreatedResponseUtil;
import tools.jackson.databind.ObjectMapper;
import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import com.kodex.employee_portal.auth.dto.RegisterUserResponse;
import com.kodex.employee_portal.config.KeycloakProperties;
import com.kodex.employee_portal.integration.exception.KeycloakException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class KeycloakUserClient {

    private final Keycloak keycloak;
    private final KeycloakProperties keycloakProperties;
    private final ObjectMapper objectMapper;

    public RegisterUserResponse createUser(RegisterUserRequest request) {

        UsersResource usersResource = keycloak
                .realm(keycloakProperties.getRealm())
                .users();

        UserRepresentation user = createUserRepresentation(request);

        try (Response response = usersResource.create(user)) {

            if (response.getStatus() == 409) {
                throw new KeycloakException("Username or email already exists", HttpStatus.CONFLICT);
            }

            if (response.getStatus() != 201) {
                throw new KeycloakException("Failed to create user", HttpStatus.BAD_REQUEST);
            }

            String userId = CreatedResponseUtil.getCreatedId(response);

            return new RegisterUserResponse(
                    userId,
                    request.username(),
                    request.email(),
                    request.firstName(),
                    request.lastName()
            );

        } catch (KeycloakException e) {
            throw e;

        } catch (ProcessingException | WebApplicationException e) {
            throw new KeycloakException("Identity service unavailable", e);
        }
    }

    public void deleteUser(String userId) {
        try {
            keycloak.realm(keycloakProperties.getRealm())
                    .users()
                    .get(userId)
                    .remove();
        } catch (WebApplicationException e) {
            throw new KeycloakException("Failed to delete user: " + userId, e);
        }
    }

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

    private UserRepresentation createUserRepresentation(RegisterUserRequest userDto) {
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername(userDto.username());
        user.setEmail(userDto.email());
        user.setFirstName(userDto.firstName());
        user.setLastName(userDto.lastName());
        user.setEmailVerified(false);

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(userDto.password());
        credential.setTemporary(false);
        user.setCredentials(Collections.singletonList(credential));

        return user;
    }
}