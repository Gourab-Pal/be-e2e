package com.gourab.bee2e.helpers;

import com.gourab.bee2e.constants.Endpoints;
import com.gourab.bee2e.models.request.AuthLoginRequest;
import com.gourab.bee2e.utils.RequestSpecFactory;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthHelper {
    public Response login(AuthLoginRequest request) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post(Endpoints.LOGIN);
    }
}
