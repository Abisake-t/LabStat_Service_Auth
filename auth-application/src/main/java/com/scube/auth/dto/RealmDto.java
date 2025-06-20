package com.scube.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.keycloak.representations.idm.IdentityProviderRepresentation;
import org.keycloak.representations.idm.RealmRepresentation;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RealmDto {
    private String id;
    private String realm;
    private String displayName;
    private List<String> identityProviders;
    private List<RealmImage> images;
    private RealmImage logo;
    private String primaryDisplay;
    private String secondaryDisplay;

    public RealmDto(RealmRepresentation realmRepresentation) {
        this.id = realmRepresentation.getId();
        this.realm = realmRepresentation.getRealm();
        this.displayName = realmRepresentation.getDisplayName();
        if (ObjectUtils.isEmpty(this.displayName))
            this.displayName = this.realm;
        this.identityProviders = realmRepresentation.getIdentityProviders().stream()
                .filter(IdentityProviderRepresentation::isEnabled)
                .map(IdentityProviderRepresentation::getProviderId)
                .sorted()
                .toList();
        this.logo = new RealmImage("/logos/schenectadyLogo.png", "Schenectady Logo");
        this.primaryDisplay = "Welcome!";
        this.secondaryDisplay = "For account access, kindly sign in below. New here? Click \"Sign Up\" to establish your account.";
        this.images = List.of(
                new RealmImage("/images/loginBackground2.jpg", "Login Background 2"),
                new RealmImage("/images/loginBackground4.jpg", "Login Background 4")
        );
    }
}
