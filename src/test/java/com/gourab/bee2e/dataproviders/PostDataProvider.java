package com.gourab.bee2e.dataproviders;

import org.testng.annotations.DataProvider;

import java.util.UUID;

public class PostDataProvider {

    @DataProvider(name = "validPostData")
    public static Object[][] validPostData() {
        return new Object[][] {
                {1, "SDET API Automation" + UUID.randomUUID(), "This is a dummy post created by SDET admin user at " + System.currentTimeMillis()},
                {1, "QA API Automation" + UUID.randomUUID(), "This is a dummy post created by QA admin user at " + System.currentTimeMillis()}
        };
    }
}
