package com.gourab.bee2e.factories;

import com.gourab.bee2e.helpers.PostHelper;
import com.gourab.bee2e.models.request.PostRequest;
import com.gourab.bee2e.utils.TokenManager;
import io.restassured.response.Response;

public class PostFactory {

    private final PostHelper postHelper = new PostHelper();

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
}
