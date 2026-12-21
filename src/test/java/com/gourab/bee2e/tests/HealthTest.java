package com.gourab.bee2e.tests;

import com.gourab.bee2e.factories.HealthFactory;
import com.gourab.bee2e.validators.HealthValidator;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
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
    @Epic("Backend API Automation")
    @Feature("Service Health")
    @Story("Health endpoint availability")
    @Description("Verify that the health endpoint returns HTTP 200 and confirms that the API and database are healthy.")
    public void verifyApplicationHealth() {
        Response response = healthFactory.getHealth();
        healthValidator.validateHealthResponse(response);
    }
}
