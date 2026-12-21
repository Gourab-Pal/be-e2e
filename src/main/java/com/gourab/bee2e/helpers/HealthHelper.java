package com.gourab.bee2e.helpers;

import com.gourab.bee2e.constants.Endpoints;
import com.gourab.bee2e.utils.RequestSpecFactory;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class HealthHelper {

    @Step("Send GET request to /api/v1/health")
    public Response getHealth() {
        return RequestSpecFactory.getDefaultRequestSpec()
                .when()
                .get(Endpoints.HEALTH);
    }
}
