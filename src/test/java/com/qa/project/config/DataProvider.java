package com.qa.project.config;

public class DataProvider {

    private final String password = "Wrong1234!";
    private final String phoneNumber = "5533456677";
    private String webBaseUrl;

    public static String getWebBaseUrl() {
        return JsonReader.getJsonNodeString("/web/baseUrl");
    }

    public static String getMarketsPageUrl() {
        return JsonReader.getJsonNodeString("/web/marketsPageUrl");
    }

    public static String getApiBaseUrl() {
        return JsonReader.getJsonNodeString("/api/baseUrl");
    }

    public String getPassword() {
        return this.password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
