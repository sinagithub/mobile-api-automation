package com.qa.project.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.qa.project.api.models.User;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {

    private String accessToken;

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }






}
