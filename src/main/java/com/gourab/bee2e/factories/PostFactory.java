package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.PostHelper;
import com.gourab.bee2e.models.request.PartialPostUpdateRequest;
import com.gourab.bee2e.models.request.PostRequest;
import com.gourab.bee2e.models.response.PostResponse;
import com.gourab.bee2e.utils.TokenManager;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class PostFactory {

    private final PostHelper postHelper = new PostHelper();

    @Step("Create a post")
    public Response createPost(
            String username,
            int userId,
            String title,
            String body
    ) {
        PostRequest request = new PostRequest(userId, title, body);
        String accessToken = TokenManager.getAccessToken(username);

        return postHelper.createPost(accessToken, request);
    }

    @Step("Retrieve a post by ID")
    public Response getPostByPostId(String username, String postId) {
        return postHelper.getPostByPostId(
                TokenManager.getAccessToken(username),
                postId
        );
    }

    @Step("Partially update a post")
    public Response partialPostUpdate(
            String username,
            String updatedTitle,
            String postId
    ) {
        PartialPostUpdateRequest request = new PartialPostUpdateRequest(updatedTitle);
        return postHelper.partialPostUpdate(
                TokenManager.getAccessToken(username),
                request,
                postId
        );
    }

    @Step("Fully update a post")
    public Response fullPostUpdate(
            String username,
            int userId,
            String title,
            String body,
            String postId
    ) {
        PostRequest request = new PostRequest(userId, title, body);
        return postHelper.fullPostUpdate(
                TokenManager.getAccessToken(username),
                request,
                postId
        );
    }

    @Step("Delete a post by ID")
    public Response deletePostByPostId(String username, String postId) {
        return postHelper.deletePostByPostId(
                TokenManager.getAccessToken(username),
                postId
        );
    }
}
