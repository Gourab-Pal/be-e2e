package com.gourab.bee2e.constants;

import java.util.List;

public final class CommonConstants {

    private CommonConstants() {}

    // admin credentials
    public static final String ADMIN_USERNAME = "admin";
    public static final String ADMIN_PASSWORD = "Password@123";
    public static final String ADMIN_ROLE = "admin";
    public static final List<String> ADMIN_SCOPES = List.of("*");

    // editor credentials
    public static final String EDITOR_USERNAME = "editor";
    public static final String EDITOR_PASSWORD = "Password@123";
    public static final String EDITOR_ROLE = "editor";
    public static final List<String> EDITOR_SCOPES = List.of("*:read", "*:create", "*:update");

    // admin credentials
    public static final String VIEWER_USERNAME = "viewer";
    public static final String VIEWER_PASSWORD = "Password@123";
    public static final String VIEWER_ROLE = "viewer";
    public static final List<String> VIEWER_SCOPES = List.of("*:read");
}
