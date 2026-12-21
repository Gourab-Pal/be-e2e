package com.gourab.bee2e.validators;

import com.gourab.bee2e.models.response.DeletePostResponse;
import com.gourab.bee2e.models.response.PostResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;

public class PostValidator {

    @Step("Validate post creation response")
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

    @Step("Validate post retrieval response")
    public void validateGetByPostIdResponse(
            Response response,
            String expectedPostId,
            int expectedUserId,
            String expectedTitle,
            String expectedBody
    ) {
        Assert.assertEquals(response.getStatusCode(), 200, "status code is not 200");

        PostResponse postResponse = response.as(PostResponse.class);

        // validations
        Assert.assertEquals(postResponse.getPostId(), expectedPostId, "post id mismatch");
        Assert.assertEquals(postResponse.getUserId(), expectedUserId, "user id mismatch");
        Assert.assertEquals(postResponse.getTitle(), expectedTitle, "title mismatch");
        Assert.assertEquals(postResponse.getBody(), expectedBody, "body mismatch");

        Assert.assertNotNull(response.jsonPath().getString("thumbnail"));
    }

    @Step("Validate partial post update response")
    public void validatePartialPostUpdate(Response response, String expectedTitle) {
        Assert.assertEquals(response.getStatusCode(), 200, "status code is not 200");

        PostResponse postResponse = response.as(PostResponse.class);

        // validations
        Assert.assertEquals(postResponse.getTitle(), expectedTitle, "title update failed");
    }

    @Step("Validate full post update response")
    public void validateFullPostUpdate(
            Response response,
            int expectedUserId,
            String expectedPostId,
            String expectedTitle,
            String expectedBody
    ) {
        Assert.assertEquals(response.getStatusCode(), 200, "status code is not 200");
        PostResponse postResponse = response.as(PostResponse.class);

        // validation
        Assert.assertEquals(postResponse.getUserId(), expectedUserId, "userid mismatch");
        Assert.assertEquals(postResponse.getPostId(), expectedPostId, "post id mismatch");
        Assert.assertEquals(postResponse.getTitle(), expectedTitle, "title mismatch");
        Assert.assertEquals(postResponse.getBody(), expectedBody, "body mismatch");
    }

    @Step("Validate post deletion response")
    public void validateDeletePost(
            Response response,
            String postId
    ) {
        Assert.assertEquals(response.getStatusCode(), 200, "status code is not 200");
        DeletePostResponse deletePostResponse = response.as(DeletePostResponse.class);

        // validation
        Assert.assertTrue(deletePostResponse.getMessage().contains("deleted successfully"), "deleted successfully is not present");
        Assert.assertEquals(deletePostResponse.getPostId(), postId, "deleted post id mismatch");
        Assert.assertEquals(deletePostResponse.getResource(), "posts", "resource name mismatch");
    }
}
