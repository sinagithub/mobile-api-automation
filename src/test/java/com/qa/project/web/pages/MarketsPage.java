package com.qa.project.web.pages;

import com.qa.project.config.DataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class MarketsPage extends BasePage {
    WebDriver driver;

    String marketListDynamicXpath = "//*[@class=\"market-list mt-12\"]/a[%s]";
    String fanTokensListLinkXpath = "//a[normalize-space()='FAN']";

    public MarketsPage(WebDriver driver){
        super(driver);
    }

    public void navigateTo() throws IOException {
        driver.get(DataProvider.getMarketsPageUrl());
    }

    public void clickToFanTokensTab(){
        helper.click(By.xpath(fanTokensListLinkXpath));
    }

    public void clickNthCryptoOnList(String order){
        helper.click(By.xpath(String.format(marketListDynamicXpath,order)));
    }




}
