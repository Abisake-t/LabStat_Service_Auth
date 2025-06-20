package com.scube.auth.controllers;

import com.scube.auth.permission.Permissions;
import com.scube.auth.services.UserService;
import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.AdditionalExchangeCombination;
import com.scube.client.annotation.GenerateHttpExchange;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@RestController
@RequestMapping("user")
@GenerateHttpExchange(ServiceUrlConstant.AUTH_SERVICE)
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;

    @GetMapping("all/realm/{realmName}")
    @Operation(summary = "Get all users", description = "Returns all users of a realm")
    @ApiResponse(responseCode = "200", description = "Users found")
    @RolesAllowed(Permissions.User.GET_ALL_USERS)
    public List<UserRepresentation> getAllUsers(@PathVariable @Size(max = 255) String realmName) {
        return userService.findAllUsers(realmName);
    }

    @GetMapping("/realm/{realmName}")
    @Operation(summary = "Get user by id", description = "Returns user of a realm by id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "User found"), @ApiResponse(responseCode = "400", description = "Either userId or username must be provided")})
    @AdditionalExchangeCombination(methodName = "getUserByUserId", parameter = {"realmName", "userId"})
    @AdditionalExchangeCombination(methodName = "getUserByUsername", parameter = {"realmName", "username"})
    @RolesAllowed(Permissions.User.GET_USER)
    public UserRepresentation getUser(@PathVariable @Size(max = 255) String realmName, @RequestParam(required = false) @Size(max = 255) String userId, @RequestParam(required = false) @Size(max = 255) String username) {
        if (!ObjectUtils.isEmpty(userId)) return userService.findUserByUserId(realmName, userId);
        else if (!ObjectUtils.isEmpty(username)) return userService.findUserByUsername(realmName, username);
        else throw new ResponseStatusException(BAD_REQUEST, "Either userId or username must be provided");
    }

    @DeleteMapping("{userId}/realm/{realmName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete user", description = "Delete user of a realm by id")
    @RolesAllowed(Permissions.User.DELETE_USER)
    public void deleteUser(@PathVariable @Size(max = 255) String realmName, @PathVariable @Size(max = 255) String userId) {
        userService.deleteUser(realmName, userId);
    }
}