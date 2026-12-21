package com.gourab.bee2e.helpers;

import com.gourab.bee2e.constants.Endpoints;
import com.gourab.bee2e.models.request.PartialPostUpdateRequest;
import com.gourab.bee2e.models.request.PostRequest;
import com.gourab.bee2e.utils.RequestSpecFactory;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostHelper {

    @Step("Send POST request to /api/v1/posts")
    public Response createPost(String accessToken, PostRequest request) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post(Endpoints.POSTS);
    }

    @Step("Send GET request to /api/v1/posts/{id}")
    public Response getPostByPostId(String accessToken, String postId) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("id", postId)
                .when()
                .get(Endpoints.POST_BY_ID);
    }

    @Step("Send PATCH request to /api/v1/posts/{id}")
    public Response partialPostUpdate(String accessToken, PartialPostUpdateRequest request, String postId) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .pathParam("id", postId)
                .body(request)
                .when()
                .patch(Endpoints.POST_BY_ID);
    }

    @Step("Send PUT request to /api/v1/posts/{id}")
    public Response fullPostUpdate(String accessToken, PostRequest request, String postId) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .header("Authorization", "Bearer " + accessToken)
                .contentType(ContentType.JSON)
                .pathParam("id", postId)
                .body(request)
                .when()
                .put(Endpoints.POST_BY_ID);
    }

    @Step("Send DELETE request to /api/v1/posts/{id}")
    public Response deletePostByPostId(String accessToken, String postId) {
        return RequestSpecFactory.getDefaultRequestSpec()
                .header("Authorization", "Bearer " + accessToken)
                .pathParam("id", postId)
                .when()
                .delete(Endpoints.POST_BY_ID);
    }
}
