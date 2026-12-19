package com.gourab.bee2e.dataproviders;

import org.testng.annotations.DataProvider;

import java.util.List;

public class AuthDataProvider {

    @DataProvider(name = "validUsers")
    public static Object[][] validUsers() {
        return new Object[][] {
                {"admin", "Password@123", "admin", List.of("*")},
                {"editor", "Password@123", "editor", List.of("*:read", "*:create", "*:update")},
                {"viewer", "Password@123", "viewer", List.of("*:read")}
        };
    }
}
