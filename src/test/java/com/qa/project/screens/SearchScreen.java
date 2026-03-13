package com.qa.project.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class SearchScreen extends BaseScreen {


    private final By searchBox = AppiumBy.id("com.akakce.akakce:id/searchTextView");

    public void searchProduct(String productName) {
        helper.click(searchBox);
        helper.clearAndType(searchBox, productName);
        helper.performEditorAction("search");

    }

}
