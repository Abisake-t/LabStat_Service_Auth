package com.scube.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AllRealmDto {
    private List<RealmImage> images;
    private RealmImage logo;
    private String primaryDisplay;
    private String secondaryDisplay;
    private List<RealmDto> realms;

    public AllRealmDto(List<RealmDto> realms) {
        this.logo = new RealmImage("/logos/clerkxpressLogo.png", "ClerkXpress Logo");
        this.primaryDisplay = "Welcome!";
        this.secondaryDisplay = "Before you can access your account, you must first select your city.";
        this.images = List.of(
                new RealmImage("/images/loginBackground2.jpg", "Login Background 2"),
                new RealmImage("/images/loginBackground4.jpg", "Login Background 4")
        );
        this.realms = realms;
    }
}
