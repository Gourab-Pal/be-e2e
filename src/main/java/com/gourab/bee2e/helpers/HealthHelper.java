package com.gourab.bee2e.helpers;

import com.gourab.bee2e.config.Config;
import com.gourab.bee2e.constants.Endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class HealthHelper {

    public Response getHealth() {
        return RestAssured.given()
                .baseUri(Config.BASE_URL)
                .accept(ContentType.JSON)
                .when()
                .get(Endpoints.HEALTH);
    }
}
