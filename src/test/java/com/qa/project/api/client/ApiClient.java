package com.qa.project.api.client;

import com.qa.project.config.DataProvider;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;



public class ApiClient {


    private static String apiBaseUrl() {
        return DataProvider.getApiBaseUrl();
    }

    public static RequestSpecification request()  {
        RestAssured.baseURI = apiBaseUrl();
        return given()
                .header("Content-Type", "application/json")
                .accept("application/json");
    }

    protected RequestSpecification requestWithAccessToken(String token) {
        return request()
                .header("Authorization", "Bearer " + token);
    }


    protected Response get(String endpoint)  {
        return request()
                .when()
                .get(endpoint);
    }

    protected Response getWithAccessToken(String endpoint, String accessToken)  {
        return requestWithAccessToken(accessToken)
                .when()
                .get(endpoint);
    }

    protected Response putWithAccessToken(String endpoint, String accessToken, Object body)  {
        return requestWithAccessToken(accessToken)
                .body(body)
                .when()
                .put(endpoint);

    }

    protected Response deleteWithAccessToken(String endpoint, String accessToken)  {
        return requestWithAccessToken(accessToken)
                .when()
                .delete(endpoint);

    }

    protected Response post(String endpoint, Object body) {
        return request()
                .body(body)
                .when()
                .post(endpoint);
    }
}
