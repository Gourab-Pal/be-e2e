package com.gourab.bee2e.validators;

import com.gourab.bee2e.models.response.AuthLoginResponse;
import com.gourab.bee2e.models.response.AuthUserResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.List;

public class AuthValidator {

    @Step("Validate login response and user permissions")
    public void validateLoginResponse(Response response, String expectedUsername, String expectedRole, List<String> expectedScopes) {
        Assert.assertEquals(response.getStatusCode(), 200, "Login failed");

        // De-serialization
        AuthLoginResponse loginResponse = response.as(AuthLoginResponse.class);

        // Validations
        Assert.assertNotNull(loginResponse.getAccessToken(), "access_token is null");
        Assert.assertFalse(loginResponse.getAccessToken().isBlank(), "access_token is empty");

        Assert.assertNotNull(loginResponse.getRefreshToken(), "refresh_token is null");
        Assert.assertFalse(loginResponse.getRefreshToken().isBlank(), "refresh_token is empty");

        Assert.assertEquals(loginResponse.getTokenType(), "Bearer", "Invalid token type in response");
        Assert.assertTrue(loginResponse.getExpiresIn()>0, "Expiry in time should be positive");

        // user response validation
        AuthUserResponse userResponse = loginResponse.getUser();
        Assert.assertNotNull(userResponse, "user details is null");
        Assert.assertEquals(userResponse.getUsername(), expectedUsername, "username mismatch");
        Assert.assertEquals(userResponse.getRole(), expectedRole, "role mismatch");
        Assert.assertFalse(userResponse.getScopes().isEmpty(), "role scope is empty");
        Assert.assertEqualsNoOrder(userResponse.getScopes().toArray(), expectedScopes.toArray(), "role scope mismatch");
    }
}
