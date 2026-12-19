package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.AuthHelper;
import com.gourab.bee2e.models.request.AuthLoginRequest;
import io.restassured.response.Response;

public class AuthFactory {

    private final AuthHelper authHelper = new AuthHelper();

    public Response login(String username, String password) {
        AuthLoginRequest request = new AuthLoginRequest(username, password);
        return authHelper.login(request);
    }
}
