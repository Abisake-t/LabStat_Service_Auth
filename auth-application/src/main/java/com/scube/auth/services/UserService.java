package com.scube.auth.services;

import com.scube.auth.library.enabled_true.keycloak.services.KeycloakUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final KeycloakUserService keycloak;

    public List<UserRepresentation> findAllUsers(String realmName) {
        return keycloak.findAll(realmName);
    }

    public UserRepresentation findUserByUserId(String realmName, String userId) {
        return keycloak.findById(realmName, userId);
    }

    public UserRepresentation findUserByUserId(String userId) {
        return keycloak.findById(userId);
    }

    public UserRepresentation findUserByUsername(String realmName, String username) {
        return keycloak.findByUsername(realmName, username);
    }

    public UserRepresentation findUserByUsername(String username) {
        return keycloak.findByUsername(username);
    }

    public void deleteUser(String realmName, String userId) {
        keycloak.delete(realmName, userId);
    }
}
