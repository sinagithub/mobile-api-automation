package com.qa.project.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class HomeScreen extends BaseScreen {

    private final By continueAsGuestButton =
            AppiumBy.id("");
    private final By searchBox = AppiumBy.id("com.akakce.akakce:id/searchTextView");

    public void continueAsGuestIfNeeded() {
        if (helper.isDisplayed(continueAsGuestButton)) {
            helper.click(continueAsGuestButton);
        }
    }

    public boolean isHomeScreenDisplayed() {
        return helper.isDisplayed(continueAsGuestButton);
    }

}