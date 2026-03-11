package com.qa.project.steps;
import com.qa.project.api.client.LoginApi;
import static org.junit.jupiter.api.Assertions.*;
import com.qa.project.api.client.ProductApi;
import com.qa.project.api.client.UsersApi;
import com.qa.project.api.request.LoginRequest;
import com.qa.project.api.request.ProductsRequest;
import com.qa.project.api.response.ProductsResponse;
import com.qa.project.utils.TestRunContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ApiStepDefs {

    private final UsersApi usersApi;
    private final LoginApi loginApi;
    private final ProductApi productApi;
    private final TestRunContext testRunContext;

    public ApiStepDefs(LoginApi loginApi, ProductApi productApi){
        this.loginApi = loginApi;
        this.productApi = productApi;
        this.usersApi = new UsersApi();
        this.testRunContext = new TestRunContext();
    }

    @When("The user gets users list from users api")
    public void theUserGetsUsersListFromUsersApi() {
         testRunContext.setUsersResponse(usersApi.getUsers());
    }

    @And("Username and password extracted for the first user from users response")
    public void accessTokenExtractedForFirstUserInUsersResponse() {
        testRunContext.setUserName(testRunContext.getUsersResponse().getUsers().get(1).getusername());
        testRunContext.setUserPassword(testRunContext.getUsersResponse().getUsers().get(1).getPassword());
    }

    @When("Login request is made to Login Api with extracted credentials")
    public void loginRequestIsMadeToLoginApiWithExtractedCredentials() {
        LoginRequest loginRequest = new LoginRequest(testRunContext.getUserName(), testRunContext.getUserPassword());
        testRunContext.setAccessToken(loginApi.postLogin(loginRequest).getAccessToken());
    }

    @Then("Access token returned from api and successfully stored")
    public void accessTokenReturnedFromApiAndSuccessfullyStored() {
       assertNotNull(testRunContext.getAccessToken(),"Failed to receive access token");
    }

    @When("Request is made to products api to gather all products with limit (\\d+)$")
    public void requestIsMadeToProductsApiToGatherAllProducts(int limit) {

        testRunContext.setProductsResponse(productApi.getProducts(testRunContext.getAccessToken(),limit));
        testRunContext.setLimit(limit);
        testRunContext.setNumberOfProducts(testRunContext.getProductsResponse().getProducts().size());
    }

    @And("User gets access token from login api")
    public void userGetsAccessTokenFromLoginApi() {
        testRunContext.setUsersResponse(usersApi.getUsers());
        testRunContext.setUserName(testRunContext.getUsersResponse().getUsers().get(1).getusername());
        testRunContext.setUserPassword(testRunContext.getUsersResponse().getUsers().get(1).getPassword());
        LoginRequest loginRequest = new LoginRequest(testRunContext.getUserName(), testRunContext.getUserPassword());
        testRunContext.setAccessToken(loginApi.postLogin(loginRequest).getAccessToken());
        assertNotNull(testRunContext.getAccessToken(),"Failed to receive access token - null");
    }

    @Then("Products response contains exact number of items specified in limit")
    public void productsResponseContainsExactNumberOfItemsSpecifiedInLimit() {
        if (testRunContext.getLimit()==0){
            assertEquals(testRunContext.getNumberOfProducts(), testRunContext.getProductsResponse().getTotal());
        }
        else assertEquals(testRunContext.getNumberOfProducts(), testRunContext.getLimit());
    }


    @When("Request is made to products api to gather first products id")
    public void requestIsMadeToProductsApiToGatherFirstProductsId() {
        ProductsResponse productsResponse = productApi.getProducts(testRunContext.getAccessToken(),0);
        testRunContext.setProductsResponse(productsResponse);
        testRunContext.setProductId(productsResponse.getProducts().get(0).getId());
        testRunContext.setProductTitle(productsResponse.getProducts().get(0).getTitle());
    }

    @When("Request is made to update product title of the first product")
    public void requestIsMadeToUpdateProductTitleOfTheFirstProduct() {
        int productId = testRunContext.getProductId();
        String productTitle = testRunContext.getProductTitle();
        ProductsRequest productsRequest = new ProductsRequest();
        productsRequest.setTitle(productTitle + "-Updated");
        testRunContext.setProductTitle(productTitle + "-Updated");
        ProductsResponse productsResponse = productApi.updateProduct(testRunContext.getAccessToken(),productId,productsRequest);
        testRunContext.setProductTitleUpdated(productsResponse.getTitle());
    }

    @Then("Product title updated successfully")
    public void productTitleUpdatedSuccessfully() {
        assertEquals(testRunContext.getProductTitle(), testRunContext.getProductTitleUpdated());
    }

    @And("Product deleted successfully")
    public void productDeletedSuccessfully() {
        assertEquals("true", productApi.deleteProduct(testRunContext.getAccessToken(), testRunContext.getProductId()).getIsDeleted());
    }


}
