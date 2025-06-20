package com.scube.auth.controllers;

import com.scube.auth.library.MyOpenIdClaimSet;
import com.scube.auth.permission.Permissions;
import com.scube.auth.services.UserService;
import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/me/user")
@GenerateHttpExchange(ServiceUrlConstant.AUTH_SERVICE)
@RequiredArgsConstructor
public class LoggedInUserController {
    private final UserService userService;

    @GetMapping("profile")
    @Operation(summary = "Get user profile", description = "Returns user profile")
    @ApiResponse(responseCode = "200", description = "User profile found")
    @RolesAllowed(Permissions.LoggedInUser.GET_USER_PROFILE)
    public MyOpenIdClaimSet getUserProfile(@AuthenticationPrincipal MyOpenIdClaimSet claimSet) {
        return claimSet;
    }

    @GetMapping("representation")
    @Operation(summary = "Get user by id", description = "Returns user of a realm by id")
    @RolesAllowed(Permissions.LoggedInUser.GET_USER)
    public UserRepresentation getUser(@AuthenticationPrincipal MyOpenIdClaimSet claimSet) {
        return userService.findUserByUserId(claimSet.getRealm(), claimSet.getSubject());
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete user", description = "Delete user of a realm by id")
    @RolesAllowed(Permissions.LoggedInUser.DELETE_USER)
    public void deleteUser(@AuthenticationPrincipal MyOpenIdClaimSet claimSet) {
        userService.deleteUser(claimSet.getRealm(), claimSet.getSubject());
    }
}