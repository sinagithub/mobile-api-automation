package com.qa.project.config;
import com.qa.project.driver.MobileDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.util.Locale;

public class CucumberHooks {


    @Before
    public void beforeScenario(){
        Locale.setDefault(Locale.ENGLISH);
        MobileDriverManager.initDriver();
    }

    @After
    public void afterScenario(){
        MobileDriverManager.quitDriver();
    }
}
