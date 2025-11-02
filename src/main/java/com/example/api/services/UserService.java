package com.example.api.services;

import com.example.api.models.user.CreateUserRequest;
import com.example.api.models.user.UpdateUserRequest;
import com.example.api.routes.Routes;
import com.example.api.specs.RequestSpecFactory;
import com.example.api.specs.ResponseSpecFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    public Response listUsers(int page) {
        return given()
                .spec(RequestSpecFactory.json())
                .queryParam("page", page)
                .when()
                .get(Routes.USERS)
                .then()
                .spec(ResponseSpecFactory.success())
                .extract().response();
    }

    public Response getUserById(int id) {
        return given()
                .spec(RequestSpecFactory.json())
                .when()
                .get(Routes.userById(id))
                .then()
                .spec(ResponseSpecFactory.success())
                .extract().response();
    }

    public Response createUser(CreateUserRequest body) {
        return given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .when()
                .post(Routes.USERS)
                .then()
                .extract().response();
    }

    public Response updateUserPut(int id, UpdateUserRequest body) {
        return given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .when()
                .put(Routes.userById(id))
                .then()
                .extract().response();
    }

    public Response updateUserPatch(int id, UpdateUserRequest body) {
        return given()
                .spec(RequestSpecFactory.json())
                .body(body)
                .when()
                .patch(Routes.userById(id))
                .then()
                .extract().response();
    }

    public Response deleteUser(int id) {
        return given()
                .spec(RequestSpecFactory.json())
                .when()
                .delete(Routes.userById(id))
                .then()
                .extract().response();
    }
}


