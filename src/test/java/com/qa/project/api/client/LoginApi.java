package com.qa.project.api.client;

import com.qa.project.api.endpoints.EndPoints;
import com.qa.project.api.response.LoginResponse;

public class LoginApi extends ApiClient {

        public LoginResponse postLogin(Object body){
            return post(EndPoints.LOGIN,body)
                    .then()
                    .statusCode(200)
                    .extract().as(LoginResponse.class);
        }

}
