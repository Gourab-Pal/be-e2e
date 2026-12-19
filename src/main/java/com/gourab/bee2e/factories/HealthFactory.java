package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.HealthHelper;
import io.restassured.response.Response;

public class HealthFactory {

    private final HealthHelper healthHelper = new HealthHelper();

    public Response getHealth() {
        return healthHelper.getHealth();
    }
}
