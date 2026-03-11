package com.qa.project.utils;

import com.qa.project.api.response.ProductsResponse;
import com.qa.project.api.response.UsersResponse;

import java.math.BigDecimal;

public class TestRunContext {

    private BigDecimal currentPriceNumeric;
    private String currentPrice;
    private int amount;
    private String accessToken;
    private UsersResponse usersResponse;
    private ProductsResponse productsResponse;
    private String userName;
    private String userPassword;
    private int limit;
    private int numberOfProducts;
    private int productId;
    private String productTitle;
    private String productTitleUpdated;

    public String getCurrentPrice() {return currentPrice;}

    public void setCurrentPrice(String currentPrice) {this.currentPrice = currentPrice;}

    public BigDecimal getCurrentPriceNumeric() {return currentPriceNumeric;}

    public void setCurrentPriceNumeric(BigDecimal currentPriceNumeric) {this.currentPriceNumeric = currentPriceNumeric;}

    public int getAmount() {return amount;}

    public void setAmount(int amount) {this.amount = amount;}
    public String getAccessToken() {return accessToken;}

    public void setAccessToken(String accessToken) {this.accessToken = accessToken;}

    public UsersResponse getUsersResponse() {return usersResponse;}

    public void setUsersResponse(UsersResponse usersResponse) {this.usersResponse = usersResponse;}
    public String getUserPassword() {return userPassword;}

    public void setUserPassword(String userPassword) {this.userPassword = userPassword;}

    public String getUserName() {return userName;}

    public void setUserName(String userName) {this.userName = userName;}

    public int getNumberOfProducts() {return numberOfProducts;}

    public void setNumberOfProducts(int numberOfProducts) {this.numberOfProducts = numberOfProducts;}
    public ProductsResponse getProductsResponse() {return productsResponse;}

    public void setProductsResponse(ProductsResponse productsResponse) {this.productsResponse = productsResponse;}
    public int getLimit() {return limit;}

    public void setLimit(int limit) {this.limit = limit;}

    public int getProductId() {return productId;}
    public void setProductId(int productId) {this.productId = productId;}
    public String getProductTitle() {return productTitle;}

    public void setProductTitle(String productTitle) {this.productTitle = productTitle;}

    public String getProductTitleUpdated() {return productTitleUpdated;}

    public void setProductTitleUpdated(String productTitleUpdated) {this.productTitleUpdated = productTitleUpdated;}


}
