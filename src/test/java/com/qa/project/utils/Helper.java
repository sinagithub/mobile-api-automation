package com.qa.project.utils;

import com.qa.project.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;

public class Helper {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public Helper(WebDriver driver) {
        this.driver = driver;
        int timeout = ConfigReader.getInt("timeout");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public boolean isElementPresent(By locator) {
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        }catch (NoSuchElementException e){
            return false;
        }
    }

    public void writeText(By locator, String value){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).sendKeys(value);
    }
    public String getText(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
    public BigDecimal getNumericValue(By locator){
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        return new BigDecimal(text.replaceAll("[^0-9.,]", ""));
    }

    public WebElement getElement(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clear(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).clear();
    }

}

