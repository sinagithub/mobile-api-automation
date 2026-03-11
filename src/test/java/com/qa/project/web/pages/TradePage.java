package com.qa.project.web.pages;

import com.qa.project.config.DataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Objects;

public class TradePage extends BasePage {
    WebDriver driver;

    String priceInputId = "price";
    String amountInputId = "amount";
    String totalInputId = "total";
    String currentPriceXpath = "//h2[normalize-space()='Güncel fiyat']/following-sibling::div//p";

    public TradePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() throws IOException {
    }

    public void enterPrice(String price) {
        helper.writeText(By.id(priceInputId), price);
    }

    public void enterAmount(String amount) {
        helper.writeText(By.id(amountInputId), amount);
    }
    public String getCurrentPriceAsString(){
        return helper.getText(By.xpath(currentPriceXpath));
    }

    public BigDecimal getCurrentPriceAsNumeric(){
        return helper.getNumericValue(By.xpath(currentPriceXpath));
    }

    public BigDecimal getTotalAsNumeric(){
        return new BigDecimal(Objects.requireNonNull(helper.getElement(By.id(totalInputId)).getAttribute("modelValue")));
    }

    public String getTotalAsString(){
        return helper.getText(By.id(totalInputId));
    }


}
