package com.qa.project.steps;

import com.qa.project.config.DataProvider;
import com.qa.project.driver.DriverManager;
import com.qa.project.enums.CookieChoiceEnum;
import static org.junit.jupiter.api.Assertions.*;
import com.qa.project.utils.TestRunContext;
import com.qa.project.web.pages.HomePage;
import com.qa.project.web.pages.LoginPage;
import com.qa.project.web.pages.MarketsPage;
import com.qa.project.web.pages.TradePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.math.BigDecimal;

public class WebStepDefs {


    private final HomePage homePage;
    private final MarketsPage marketsPage;
    private final TradePage tradePage;
    private final TestRunContext testRunContext;
    private final LoginPage loginPage;
    private final DataProvider dataProvider;

    public WebStepDefs() {
        this.dataProvider = new DataProvider();
        this.loginPage = new LoginPage(DriverManager.getDriver());
        this.homePage = new HomePage(DriverManager.getDriver());
        this.marketsPage = new MarketsPage(DriverManager.getDriver());
        this.tradePage = new TradePage(DriverManager.getDriver());
        this.testRunContext = new TestRunContext();
    }

    @Given("User is navigated to homepage")
    public void navigatedToHomepage() throws IOException {
        homePage.navigateTo();
    }

    @And("User clicks markets link on Homepage")
    public void userClicksMarketsLinkOnHomepage() {
        homePage.clickMarketsLink();
    }

    @And("^\"([^”]*)\" button clicked on cookie popup on Homepage$")
    public void buttonClickedOnCookiePopupOnHomepage(String chocie) {
        CookieChoiceEnum cookieChoiceEnum = CookieChoiceEnum.valueOf(chocie);

        switch (cookieChoiceEnum) {
            case ACCEPT:
                homePage.clickAcceptButtonOnCookiePopup();
                break;
            case DECLINE:
                homePage.clickDeclineButtonOnCookiePopup();
                break;
        }
    }

    @And("Homepage is loaded successfully")
    public void homepageLoadedSuccessfully() {
        assertTrue(homePage.isPageLoaded());
    }

    @And("User clicks FAN link on Markets page")
    public void userClicksFANLinkOnMarketsPage() {
        marketsPage.clickToFanTokensTab();
    }

    @And("User selects Token in the row number \"([^\"]*)\"$")
    public void userSelectsTokenInTheRowNumber(String order) {
        marketsPage.clickNthCryptoOnList(order);
    }

    @When("User enters current price on price input")
    public void userEntersCurrentPriceOnPriceInput() {
       testRunContext.setCurrentPriceNumeric(tradePage.getCurrentPriceAsNumeric());
       tradePage.enterPrice(tradePage.getCurrentPriceAsNumeric().toString());
    }

    @And("User enters amount as \"([^\"]*)\"$")
    public void userEntersAmountAs(String amount) {
        testRunContext.setAmount(Integer.parseInt(amount));
        tradePage.enterAmount(amount);
    }

    @Then("Total price calculated correctly for given values")
    public void totalPriceCalculatedCorrectlyForGivenValues() {
        int amount = testRunContext.getAmount();
        BigDecimal currentPrice = testRunContext.getCurrentPriceNumeric();
        BigDecimal totalPrice = currentPrice.multiply(BigDecimal.valueOf(amount));
        assertTrue(tradePage.getTotalAsNumeric().compareTo(totalPrice)==0);
    }

    @And("User clicks login button in the the menu on Homepage")
    public void userClicksLoginButtonInTheTheMenuOnHomepage() {
        homePage.clickLoginButton();
    }


    @And("User enters \"([^\"]*)\" phone number$")
    public void userEntersMobilePhoneNumber(String isValid) {
        if (isValid.equals("VALID")){
            loginPage.enterPhoneNumber(dataProvider.getPhoneNumber());
        }else if (isValid.equals("INVALID")){loginPage.enterPhoneNumber("55566");}

    }

    @And("User enters invalid password")
    public void userEntersInvalidPassword() {
       loginPage.enterPassword(dataProvider.getPassword());
    }

    @When("User clicks Login button on Login Page")
    public void userClicksLoginButtonOnLoginPage() {
        loginPage.clickLoginButton();
    }

    @Then("User sees error for invalid password or phone number")
    public void userSeesErrorForInvalidPasswordOrPhoneNumber() {
        assertTrue( loginPage.isErrorShownForInvalidCredentials());
    }

    @Then("User sees error for phone number")
    public void userSeesErrorForPhoneNumber() {
        assertTrue(loginPage.isErrorShownForInvalidPhoneNumber());
    }
}

