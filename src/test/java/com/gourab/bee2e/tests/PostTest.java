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

    private final AuthFactory authFactory = new AuthFactory();
    private final AuthValidator authValidator = new AuthValidator();
    private final PostFactory postFactory = new PostFactory();
    private final PostValidator postValidator = new PostValidator();

    private PostResponse postResponse;

    @BeforeClass(alwaysRun = true)
    public void loginAsAdmin() {
        Response loginResponse = authFactory.login("admin", "Password@123");
        authValidator.validateLoginResponse(loginResponse, "admin", "admin", List.of("*"));
    }

    @Test(dataProvider = "validPostData", dataProviderClass = PostDataProvider.class)
    public void verifyCreatePost(int userId, String title, String body) {
        Response response = postFactory.createPost("admin", userId, title, body);
        postResponse = postValidator.validateCreatePostResponse(response, userId, title, body);
    }
}
