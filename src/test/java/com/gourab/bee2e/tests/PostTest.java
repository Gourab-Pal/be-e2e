package com.gourab.bee2e.tests;

import com.gourab.bee2e.constants.CommonConstants;
import com.gourab.bee2e.dataproviders.PostDataProvider;
import com.gourab.bee2e.factories.AuthFactory;
import com.gourab.bee2e.factories.PostFactory;
import com.gourab.bee2e.models.response.PostResponse;
import com.gourab.bee2e.validators.AuthValidator;
import com.gourab.bee2e.validators.PostValidator;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PostTest {

    private final AuthFactory authFactory = new AuthFactory();
    private final AuthValidator authValidator = new AuthValidator();
    private final PostFactory postFactory = new PostFactory();
    private final PostValidator postValidator = new PostValidator();

    private PostResponse adminCreatePostResponse = null;

    @BeforeClass(alwaysRun = true)
    public void loginAsAdmin() {
        Response loginResponse = authFactory.login(
                CommonConstants.ADMIN_USERNAME,
                CommonConstants.ADMIN_PASSWORD
        );

        authValidator.validateLoginResponse(
                loginResponse,
                CommonConstants.ADMIN_USERNAME,
                CommonConstants.ADMIN_ROLE,
                CommonConstants.ADMIN_SCOPES
        );
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class)
    public void verifyCreatePostForAdmin(int userId, String title, String body) {
        Response response = postFactory.createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
        adminCreatePostResponse = postValidator.validateCreatePostResponse(response, userId, title, body);
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class, dependsOnMethods = "verifyCreatePostForAdmin")
    public void verifyGetByPostIdForAdmin(int userId, String title, String body) {
        Response response = postFactory.getPostByPostId(CommonConstants.ADMIN_USERNAME, adminCreatePostResponse.getPostId());
        postValidator.validateGetByPostIdResponse(response, adminCreatePostResponse.getPostId(), userId, title, body);
    }

    @Test(dependsOnMethods = "verifyCreatePostForAdmin")
    public void verifyPartialPostUpdateForAdmin() {
        String updatedTitle = "updated post title at " + System.currentTimeMillis();
        Response response = postFactory.partialPostUpdate(
                CommonConstants.ADMIN_USERNAME,
                updatedTitle,
                adminCreatePostResponse.getPostId()
        );
        adminCreatePostResponse = postValidator.validatePartialPostUpdate(response, updatedTitle);
    }
}
