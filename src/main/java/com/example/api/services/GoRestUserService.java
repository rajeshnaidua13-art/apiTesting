package com.example.api.services;

import com.example.api.models.user.GoRestCreateUserRequest;
import com.example.api.routes.Routes;
import com.example.api.specs.RequestSpecFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GoRestUserService {

    public Response createUser(GoRestCreateUserRequest body) {
        return given()
                .spec(RequestSpecFactory.jsonWithAuth())
                .body(body)
                .when()
                .post(Routes.GOREST_USERS)
                .then()
                .extract().response();
    }
}

