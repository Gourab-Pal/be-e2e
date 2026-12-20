package com.gourab.bee2e.dataproviders;

import org.testng.annotations.DataProvider;

import java.util.UUID;

public class PostDataProvider {

    @DataProvider(name = "validPostDataAdmin")
    public static Object[][] validPostDataAdmin() {
        return new Object[][] {
                {1, "SDET API Automation", "This is a dummy post created by SDET admin user"}
        };
    }
}
