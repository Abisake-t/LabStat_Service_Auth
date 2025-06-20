package com.scube.auth.permission;

import com.scube.auth.services.RealmService;
import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
@GenerateHttpExchange(value = ServiceUrlConstant.AUTH_SERVICE)
@Validated
public class PermissionController {
    private final PermissionService permissionService;
    private final RealmService realmService;

    @PostMapping
    @Operation(summary = "Seed role to all realms")
    @RolesAllowed(Permissions.Permission.SEED_ROLES_TO_ALL_REALMS)
    public void seedRolesToAllRealms() {
        permissionService.addRoleToRealm();
    }

    @PostMapping("/{realmName}")
    @Operation(summary = "Seed role to a specific realm")
    @RolesAllowed(Permissions.Permission.SEED_ROLES_BY_REALM)
    public void seedRolesByRealm(@PathVariable @Size(max = 255) String realmName) {
        permissionService.addRoleToRealm(realmName);
    }

    @PostMapping("/seed-default-roles")
    @RolesAllowed("super-admin")
    public void seedDefaultRoles() {
        var defaultRoles = List.of(
                "auth-service-realm-create-composite-role",
                "report-service-permissions-seed-roles-to-all-realms",
                "payment-service-permissions-seed-roles-to-all-realms",
                "notification-service-permissions-seed-roles-to-all-realms",
                "license-service-permissions-seed-roles-to-all-realms",
                "image-processing-service-permissions-seed-roles-to-all-realms",
                "document-templates-service-permissions-seed-roles-to-all-realms",
                "document-service-permissions-seed-roles-to-all-realms",
                "coordinator-service-permissions-seed-roles-to-all-realms",
                "coordinator-service-permissions-seed-roles-to-all-realms-for-each-microservice",
                "config-service-permissions-seed-roles-to-all-realms",
                "calculation-service-permissions-seed-roles-to-all-realms",
                "auth-service-permissions-seed-roles-to-all-realms",
                "ai-service-permissions-seed-roles-to-all-realms"
        );

        realmService.addCompositeRolesToRole("schenectady", "super-admin", defaultRoles);
    }
}
