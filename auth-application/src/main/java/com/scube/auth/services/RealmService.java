package com.scube.auth.services;

import com.scube.auth.dto.AllRealmDto;
import com.scube.auth.dto.RealmDto;
import com.scube.auth.library.enabled_true.keycloak.services.KeycloakRealmService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.representations.idm.RealmRepresentation;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class RealmService {
    private final KeycloakRealmService keycloak;

    public AllRealmDto getAllRealms(String... excludeRealmNames) {
        var result = keycloak.getAll().stream()
                .map(RealmDto::new)
                .sorted((o1, o2) -> {
                    // put the master realm first
                    if (o1.getRealm().equals("master")) return -1;
                    else if (o2.getRealm().equals("master")) return 1;
                    else return o1.getRealm().compareTo(o2.getRealm());
                })
                .filter(realmDto -> Arrays.stream(excludeRealmNames).noneMatch(excludeRealmName -> realmDto.getRealm().equals(excludeRealmName)))
                .toList();
        return new AllRealmDto(result);
    }

    public List<String> getAllRealmNames(String... excludeRealmNames) {
        return getAllRealms(excludeRealmNames).getRealms().stream()
                .map(RealmDto::getRealm)
                .toList();
    }

    public RealmDto getRealm(String realmName) {
        var realm = keycloak.get(realmName);
        return new RealmDto(realm);
    }

    public RealmRepresentation getRealmRepresentation(String realmName) {
        return keycloak.get(realmName);
    }

    public void createRealm(RealmRepresentation realmRepresentation) {
        keycloak.create(realmRepresentation);
    }

    public void addRoleToRealm(String realmName, String roleName) {
        keycloak.addRole(realmName, roleName);
    }

    public void addCompositeRolesToRole(String realmName, String roleName, List<String> strings) {
        keycloak.addCompositeRoles(realmName, roleName, strings);
    }

    public String getRealmName(String realmName) {
        return keycloak.getName(realmName);
    }
}