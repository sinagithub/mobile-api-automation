package com.qa.project.api.client;

import com.qa.project.api.endpoints.EndPoints;
import com.qa.project.api.response.UsersResponse;

public class UsersApi extends ApiClient {

        public UsersResponse getUsers(){
            return get(EndPoints.USERS)
                    .then()
                    .statusCode(200)
                    .extract().as(UsersResponse.class);
        }

}
