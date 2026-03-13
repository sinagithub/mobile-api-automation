package com.qa.project.driver;

import io.appium.java_client.AppiumDriver;

public class MobileDriverManager {

    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();

    private MobileDriverManager() {
    }

    public static void initDriver() {
        if (driverThreadLocal.get() == null) {
            AppiumDriver driver = MobileDriverFactory.createDriver();
            driverThreadLocal.set(driver);
        }
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = driverThreadLocal.get();

        if (driver == null) {
            throw new IllegalStateException("Driver not initialized.");
        }

        return driver;
    }

    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();

        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}