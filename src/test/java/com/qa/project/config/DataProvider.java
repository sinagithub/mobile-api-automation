package com.qa.project.config;

public class DataProvider {

    public static String getApiBaseUrl() {
        return JsonReader.getJsonNodeString("/api/baseUrl");
    }

}
