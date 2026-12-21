package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.HealthHelper;
import io.restassured.response.Response;
import io.qameta.allure.Step;

public class HealthFactory {

    private final HealthHelper healthHelper = new HealthHelper();

    @Step("Request application health")
    public Response getHealth() {
        return healthHelper.getHealth();
    }
}
