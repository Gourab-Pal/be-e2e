package com.gourab.bee2e.tests;

import com.gourab.bee2e.dataproviders.AuthDataProvider;
import com.gourab.bee2e.factories.AuthFactory;
import com.gourab.bee2e.validators.AuthValidator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

public class AuthTest {

    AuthFactory authFactory;
    AuthValidator authValidator;

    public AuthTest() {
        authFactory = new AuthFactory();
        authValidator = new AuthValidator();
    }

    @Test(dataProvider = "validUsers", dataProviderClass = AuthDataProvider.class)
    @Epic("Backend API Automation")
    @Feature("Authentication")
    @Story("Login with valid credentials")
    @Description("Verify that admin, editor and viewer users can log in successfully and receive the expected role and permissions.")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("QA Automation")
    public void verifyLoginWithValidCredentials(
            String username,
            String password,
            String expectedRole,
            List<String> expectedScopes
    ) {
        Response response = authFactory.login(username, password);
        authValidator.validateLoginResponse(response, username, expectedRole, expectedScopes);
    }
}
