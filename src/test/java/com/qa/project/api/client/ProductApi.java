package com.qa.project.api.client;

import com.qa.project.api.endpoints.EndPoints;
import com.qa.project.api.request.ProductsRequest;
import com.qa.project.api.response.ProductsResponse;

public class ProductApi extends ApiClient {

    public ProductsResponse getProducts(String accessToken, int limit) {
        String endpoint = EndPoints.PRODUCTS + "?limit=" + limit;
        return getWithAccessToken(endpoint, accessToken)
                .then()
                .statusCode(200)
                .extract().as(ProductsResponse.class);
    }

    public ProductsResponse updateProduct(String accessToken, int productId, ProductsRequest body) {
        String endpoint = EndPoints.PRODUCTS + productId;
        return putWithAccessToken(endpoint, accessToken, body)
                .then()
                .statusCode(200)
                .extract().as(ProductsResponse.class);
    }

    public ProductsResponse deleteProduct(String accessToken, int productId) {
        String endpoint = EndPoints.PRODUCTS + productId;
        return deleteWithAccessToken(endpoint, accessToken)
                .then()
                .statusCode(200)
                .extract().as(ProductsResponse.class);
    }

}
