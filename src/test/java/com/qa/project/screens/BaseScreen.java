package com.qa.project.screens;

import com.qa.project.driver.MobileDriverManager;
import com.qa.project.utils.Helper;
import io.appium.java_client.AppiumDriver;

public abstract class BaseScreen {

    protected Helper helper;
    protected AppiumDriver driver;

    protected BaseScreen() {
        this.driver = MobileDriverManager.getDriver();
        this.helper = new Helper(driver);
    }
}