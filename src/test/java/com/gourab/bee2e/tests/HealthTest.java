package com.gourab.bee2e.tests;

import com.gourab.bee2e.factories.HealthFactory;
import com.gourab.bee2e.validators.HealthValidator;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class HealthTest {

    private final HealthFactory healthFactory;
    private final HealthValidator healthValidator;

    public HealthTest() {
        healthFactory = new HealthFactory();
        healthValidator = new HealthValidator();
    }

    @Test
    public void verifyApplicationHealth() {
        Response response = healthFactory.getHealth();
        healthValidator.validateHealthResponse(response);
    }
}
