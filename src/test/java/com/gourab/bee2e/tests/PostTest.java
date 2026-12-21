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

    // private helper to create post for test methods in this class
    private PostResponse createPost(String username, int userId, String title, String body) {
        Response response = postFactory.createPost(username, userId, title, body);
        return postValidator.validateCreatePostResponse(response, userId, title, body);
    }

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
        createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class)
    public void verifyGetByPostIdForAdmin(int userId, String title, String body) {
        PostResponse postResponse = createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
        Response response = postFactory.getPostByPostId(CommonConstants.ADMIN_USERNAME, postResponse.getPostId());
        postValidator.validateGetByPostIdResponse(response, postResponse.getPostId(), userId, title, body);
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class)
    public void verifyPartialPostUpdateForAdmin(int userId, String title, String body) {
        PostResponse postResponse = createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
        String updatedTitle = "updated post title at " + System.currentTimeMillis();
        Response response = postFactory.partialPostUpdate(
                CommonConstants.ADMIN_USERNAME,
                updatedTitle,
                postResponse.getPostId()
        );
        postValidator.validatePartialPostUpdate(response, updatedTitle);
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class)
    public void verifyFullPostUpdateForAdmin(int userId, String title, String body) {
        PostResponse postResponse = createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
        String updatedTitle = "updated post title at " + System.currentTimeMillis();
        String updatedBody = "updated body content at " + System.currentTimeMillis();
        Response response = postFactory.fullPostUpdate(
                CommonConstants.ADMIN_USERNAME,
                userId,
                updatedTitle,
                updatedBody,
                postResponse.getPostId()
        );
        postValidator.validateFullPostUpdate(response, userId, postResponse.getPostId(), updatedTitle, updatedBody);
    }

    @Test(dataProvider = "validPostDataAdmin", dataProviderClass = PostDataProvider.class)
    public void verifyDeleteByPostIdForAdmin(int userId, String title, String body) {
        PostResponse postResponse = createPost(CommonConstants.ADMIN_USERNAME, userId, title, body);
        Response response = postFactory.deletePostByPostId(CommonConstants.ADMIN_USERNAME, postResponse.getPostId());
        postValidator.validateDeletePost(response, postResponse.getPostId());
    }
}
