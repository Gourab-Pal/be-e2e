package com.gourab.bee2e.constants;

public final class Endpoints {

    private Endpoints() {} // this restricts object creation of this class

    public static final String HEALTH = "/api/v1/health";

    // Authentication
    public static final String LOGIN = "/api/v1/auth/login";
    public static final String GET_CURRENT_USER = "/api/v1/auth/me";

    // Posts
    public static final String POSTS = "/api/v1/posts";
    public static final String POST_BY_ID = "/api/v1/posts/{id}";
}
