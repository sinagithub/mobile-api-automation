package com.qa.project.web.pages;

import com.qa.project.utils.Helper;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected Helper helper;
    protected WebDriver driver;

    protected BasePage (WebDriver driver) {
        this.driver = driver;
        this.helper = new Helper(driver);
    }
}
