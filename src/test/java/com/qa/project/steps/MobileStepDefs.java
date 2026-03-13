package com.qa.project.steps;


import com.qa.project.screens.FilterScreen;
import com.qa.project.screens.ProductDetailScreen;
import com.qa.project.screens.ResultsScreen;
import com.qa.project.screens.SearchScreen;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class MobileStepDefs {

    SearchScreen searchScreen = new SearchScreen();
    ResultsScreen resultsScreen = new ResultsScreen();
    FilterScreen filterScreen = new FilterScreen();
    ProductDetailScreen productDetailScreen = new ProductDetailScreen();

    @Given("User searches for \"([^\"]*)\" on Home Screen$")
    public void userSearchesForHomeScreen(String product)  {
        searchScreen.searchProduct(product);
    }

    @Then("User should see search results successfully")
    public void userShouldSeeSuccessfullSearchResult() {
        Assertions.assertTrue(resultsScreen.isSearchResultsScreenDisplayed(), "Search results screen not loaded.");
    }

    @Given("User filters results for resolution as \"([^\"]*)\"$")
    public void userFiltersResultsWithResolution(String resolution)  {
        resultsScreen.clickFilterProducts();
        filterScreen.clickFilterWithText(resolution);
        filterScreen.clickViewProducts();
    }

    @And("User sorts products for Price in descending order")
    public void userSortsProductsForPriceInDescendingOrder() {
       resultsScreen.clickSortArea();
       resultsScreen.clickSortInDescending();

    }


    @When("User clicks {int}th product")
    public void userClicksNthProduct(int productIndex) {
        resultsScreen.clickNthProduct(10);
    }

    @When("User clicks Go To Product button")
    public void userClicksGoToProductButton() {
       resultsScreen.clickGoToProduct();
    }

    @Then("Go to Seller button should exist")
    public void goToSellerButtonShouldExist() {
        Assertions.assertTrue(productDetailScreen.isGoToSellerButtonExist());

    }
}