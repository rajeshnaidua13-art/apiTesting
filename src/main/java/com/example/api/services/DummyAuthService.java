package com.example.api.services;

import com.example.api.specs.RequestSpecFactory;
import com.example.api.specs.ResponseSpecFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DummyAuthService {
    private static final String LOGIN = "/auth/login";

    public Response login(Object body) {
        return given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .when()
                .post(LOGIN)
                .then()
                .spec(ResponseSpecFactory.success())
                .extract().response();
    }
}


