package com.qa.project.config;
import com.qa.project.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class CucumberHooks {


    @Before(value="@web" ,order=0)
    public void beforeScenario(){
        DriverManager.initDriver();
    }

    @Before(value="@web", order=1)
    public void clearCookies(){
        DriverManager.getDriver().manage().deleteAllCookies();
    }

    @After(value="@web")
    public void afterScenario(){
        DriverManager.quitDriver();
    }
}
