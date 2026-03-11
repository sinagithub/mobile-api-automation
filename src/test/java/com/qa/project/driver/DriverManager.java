package com.qa.project.driver;

import com.qa.project.config.ConfigReader;
import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void initDriver() {
        if (driver.get() != null) {
            return;
        }

        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");

        driver.set(WebDriverFactory.createDriver(browser, headless));

    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException("Driver not initiated");
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
