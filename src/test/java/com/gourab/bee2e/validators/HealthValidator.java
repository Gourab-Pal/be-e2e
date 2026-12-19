package com.gourab.bee2e.validators;

import io.restassured.response.Response;
import org.testng.Assert;

public class HealthValidator {

    public void validateHealthResponse(Response response) {
        int statusCode = response.getStatusCode();
        String status = response.jsonPath().getString("status");
        String timestamp = response.jsonPath().getString("timestamp");
        int uptime = response.jsonPath().getInt("uptimeSeconds");
        String dbStatus = response.jsonPath().getString("database.status");
        int dbLatencyMs = response.jsonPath().getInt("database.latencyMs");

        Assert.assertEquals(statusCode, 200, "Health API status code mismatch");
        Assert.assertEquals(status, "ok", "API health status is not OK");
        Assert.assertNotNull(timestamp, "Timestamp should not be null");
        Assert.assertTrue(uptime>=0, "Uptime should not be negative");
        Assert.assertEquals(dbStatus, "connected", "Database is not connected");
        Assert.assertTrue(dbLatencyMs>=0, "Database latency should not be negative");
    }
}
