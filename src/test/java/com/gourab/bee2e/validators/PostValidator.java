package com.gourab.bee2e.validators;

import com.gourab.bee2e.models.response.PostResponse;
import io.restassured.response.Response;
import org.testng.Assert;

public class PostValidator {

    public PostResponse validateCreatePostResponse(
            Response response,
            int expectedUserId,
            String expectedTitle,
            String expectedBody
    ) {
        Assert.assertEquals(response.getStatusCode(), 201, "post creation status code is not 201");

        PostResponse postResponse = response.as(PostResponse.class);

        // Validations
        Assert.assertNotNull(postResponse.getPostId(), "post id is null");
        Assert.assertTrue(postResponse.getPostId().contains("local-"), "post id does not contain local keyword");
        Assert.assertEquals(postResponse.getUserId(), expectedUserId, "userid mismatch");
        Assert.assertEquals(postResponse.getTitle(), expectedTitle, "title mismatch");
        Assert.assertEquals(postResponse.getBody(), expectedBody, "body mismatch");

        return postResponse;
    }
}
