package com.qa.project.driver;

import com.qa.project.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileDriverFactory {

    private MobileDriverFactory() {
    }

    public static AppiumDriver createDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setDeviceName("emulator-5554")
                    .setAppPackage("com.akakce.akakce")
                    .setAppWaitActivity("*,com.akakce.akakce.*")
                    .setNoReset(true);

            AndroidDriver driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"),
                    options
            );

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("timeout")));
            return driver;

        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL.", e);
        }
    }
}