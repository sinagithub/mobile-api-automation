package com.qa.project.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {


    String phoneNumberId = "phoneNumber";
    String passwordId = "password";
    String loginButtonXpath = "//button[normalize-space()='Giriş yap']";
    String wrongCredentialsWarningHeaderXpath = "//p[contains(normalize-space(),'Cep telefonu numaranız ya da parolanız hatalı')]";
    String wrongPhoneNumberWarningHeaderXpath = "//p[contains(normalize-space(),'Geçerli bir cep telefonu numarası girin.')]";



    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterPhoneNumber(String phoneNumber){
        helper.writeText(By.id(phoneNumberId),phoneNumber);
    }

    public void enterPassword(String password){
        helper.writeText(By.id(passwordId),password);
    }

    public void clickLoginButton(){
        helper.click(By.xpath(loginButtonXpath));
    }

    public boolean isErrorShownForInvalidCredentials(){
        return helper.isElementPresent(By.xpath(wrongCredentialsWarningHeaderXpath));
    }

    public boolean isErrorShownForInvalidPhoneNumber(){
        return helper.isElementPresent(By.xpath(wrongPhoneNumberWarningHeaderXpath));
    }



}
