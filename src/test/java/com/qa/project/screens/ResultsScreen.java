package com.qa.project.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.*;

public class ResultsScreen extends BaseScreen {

    private final String filterButton = ("com.akakce.akakce:id/filterText");
    private final String searcResultTitle = ("com.akakce.akakce:id/campaignTitle");
    private final String sortProductsArea = ("com.akakce.akakce:id/sortArea");
    private final By productName = AppiumBy.id("com.akakce.akakce:id/name");
    private final By goToProduct = AppiumBy.id("com.akakce.akakce:id/detailBtnTextView");

    public boolean isSearchResultsScreenDisplayed() {
        return helper.isDisplayed(AppiumBy.id(searcResultTitle));
    }

    public void clickFilterProducts(){
        helper.scrollToId(filterButton);
        helper.click(AppiumBy.id(filterButton));
    }

    public void clickSortArea(){
        helper.scrollToId(sortProductsArea);
        helper.click(AppiumBy.id(sortProductsArea));
    }

    public void clickSortInDescending(){
        helper.clickByText("En Yüksek Fiyat");
    }


    public void clickNthProduct(int targetIndex) {

        List<String> foundProductTexts = new ArrayList<>();
        Set<String> uniqueCheck = new HashSet<>();

        boolean itemFound = false;

        while (foundProductTexts.size() < targetIndex) {

            List<WebElement> currentProducts = driver.findElements(productName);

            for (WebElement product : currentProducts) {
                String text = product.getText();


                if (!uniqueCheck.contains(text)) {
                    uniqueCheck.add(text);
                    foundProductTexts.add(text);
                }

                if (foundProductTexts.size() == targetIndex) {
                    product.click();
                    itemFound = true;
                    break;
                }
            }
            if (itemFound) break;

            helper.scrollDown();
        }
    }

    public void clickGoToProduct(){
        helper.click(goToProduct);
    }

}
