package com.qa.project.web.pages;

import com.qa.project.config.DataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    String marketsLinkXpath = "//a[@href='/markets']";
    String acceptCookieButtonXpath = "//button[normalize-space()='Çerezleri kabul et']";
    String declineCookieButtonXpath = "//button[normalize-space()='Opsiyonel çerezleri reddet']";
    String createAccountButtonXpath = "//a[normalize-space()='Hesap oluştur']";
    String loginButtonXpath = "//a[normalize-space()='Giriş yap']";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(DataProvider.getWebBaseUrl());
    }

    public boolean isPageLoaded() {
        return helper.isElementPresent(By.xpath(createAccountButtonXpath));
    }

    public void clickMarketsLink() {
        helper.click(By.xpath(marketsLinkXpath));
    }

    public void clickAcceptButtonOnCookiePopup() {
        helper.click(By.xpath(acceptCookieButtonXpath));
    }

    public void clickDeclineButtonOnCookiePopup() {
            helper.click(By.xpath(declineCookieButtonXpath));
    }

    public void clickLoginButton() {
        helper.click(By.xpath(loginButtonXpath));
    }


}
