package com.qa.project.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Helper {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public Helper(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void performEditorAction(String action) {
        driver.executeScript("mobile: performEditorAction", Map.of("action", action));
    }

    public void clickByText(String text) {
        click(AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + text + "\")"
        ));
    }


    public void clearAndType(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    public void scrollToId(String id) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"" + id + "\"))"));
    }

    public void swipeUpInsideSheet(By sheetLocator) {
        WebElement sheet = wait.until(ExpectedConditions.visibilityOfElementLocated(sheetLocator));

        Point location = sheet.getLocation();
        Dimension size = sheet.getSize();

        int centerX = location.getX() + size.getWidth() / 2;

        int startY = location.getY() + (int) (size.getHeight() * 0.70);
        int endY   = location.getY() + (int) (size.getHeight() * 0.45);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(350), PointerInput.Origin.viewport(), centerX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    public void scrollToTextInSheet(By sheetLocator, String text) {
        By textLocator = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + text + "\")"
        );

        for (int i = 0; i < 6; i++) {
            if (!driver.findElements(textLocator).isEmpty()) {
                return;
            }
            swipeUpInsideSheet(sheetLocator);
        }

        throw new RuntimeException("Text not found: " + text);
    }


    public void scrollDown() {
        int startX = driver.manage().window().getSize().getWidth() / 2;
        int startY = (int) (driver.manage().window().getSize().getHeight() * 0.8);
        int endY = (int) (driver.manage().window().getSize().getHeight() * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence scroll = new Sequence(finger, 1);
        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(scroll));


        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
    }

    public boolean isElementPresentWithText(String text) {
        By textLocator = AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + text + "\")"
        );

        return !driver.findElements(textLocator).isEmpty();
    }
}