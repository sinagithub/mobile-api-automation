package com.qa.project.screens;

import org.openqa.selenium.By;

public class FilterScreen extends BaseScreen {
    private final By categorySwipeContainer = By.id("com.akakce.akakce:id/productRecycler");
    private final By viewProductsButton = By.id("com.akakce.akakce:id/apply");

    public void clickFilterWithText(String text){
        helper.scrollToTextInSheet(categorySwipeContainer, text);
        helper.clickByText(text);

    }

    public void clickViewProducts(){
        helper.click(viewProductsButton);
    }
}
