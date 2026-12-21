package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.AuthHelper;
import com.gourab.bee2e.models.request.AuthLoginRequest;
import com.gourab.bee2e.models.response.AuthLoginResponse;
import com.gourab.bee2e.utils.TokenManager;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class AuthFactory {

    private final AuthHelper authHelper = new AuthHelper();

    @Step("Authenticate user")
    public Response login(String username, String password) {
        AuthLoginRequest request = new AuthLoginRequest(username, password);
        Response response = authHelper.login(request);

        // De-serialize
        if(response.getStatusCode()==200) {
            AuthLoginResponse session = response.as(AuthLoginResponse.class);
            TokenManager.saveSession(username, session);
        }

        return response;
    }
}
