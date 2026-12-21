
package com.gourab.bee2e.utils;

import com.gourab.bee2e.config.Config;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {

    private RequestSpecFactory() {} // Prevent object creation

    public static RequestSpecification getDefaultRequestSpec() {

        return RestAssured.given()
                .baseUri(Config.BASE_URL)
                .accept(ContentType.JSON)
                .config(RestAssuredConfig.config().logConfig(LogConfig.logConfig()
                                        .enablePrettyPrinting(true)
                                        .blacklistDefaultSensitiveHeaders()
                                        .blacklistHeader("Set-Cookie", "X-Playground-Identity")))
                .filter(new RequestLoggingFilter())
                .filter(new ResponseLoggingFilter())
                .filter(new AllureHttpExchangeFilter());
    }
}
