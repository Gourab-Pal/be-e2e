package com.gourab.bee2e.tests;

import com.gourab.bee2e.dataproviders.PostDataProvider;
import com.gourab.bee2e.factories.AuthFactory;
import com.gourab.bee2e.factories.PostFactory;
import com.gourab.bee2e.models.response.PostResponse;
import com.gourab.bee2e.validators.AuthValidator;
import com.gourab.bee2e.validators.PostValidator;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class PostTest {

    private final AuthFactory authFactory;
    private final AuthValidator authValidator;
    private final PostFactory postFactory;
    private final PostValidator postValidator;

    private PostResponse postResponse;

    public PostTest(
            AuthFactory authFactory,
            AuthValidator authValidator,
            PostFactory postFactory,
            PostValidator postValidator
    ) {
        this.authFactory = new AuthFactory();
        this.authValidator = new AuthValidator();
        this.postFactory = new PostFactory();
        this.postValidator = new PostValidator();
    }

    @BeforeClass(alwaysRun = true)
    public void loginAsAdmin() {
        Response loginResponse = authFactory.login("admin", "Password@123");
        authValidator.validateLoginResponse(loginResponse, "admin", "admin", List.of("*"));
    }

    @Test(dataProvider = "validPostData", dataProviderClass = PostDataProvider.class)
    public void verifyCreatePost(int userId, String title, String body) {
        Response response = postFactory.createPost("admin", userId, title, body);
        postResponse = postValidator.validateCreatePostResponse(response, userId, title, body);

        System.out.println("CREATED POST ID: " + postResponse.getPostId());
    }
}
