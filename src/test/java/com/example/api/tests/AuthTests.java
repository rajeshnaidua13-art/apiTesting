package com.example.api.tests;

import com.example.api.base.BaseTest;
import com.example.api.routes.Routes;
import com.example.api.specs.RequestSpecFactory;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AuthTests extends BaseTest {

    @Test(description = "Authentication: valid credentials return token")
    public void testValidLogin() {
        String payload = "{\n  \"email\": \"eve.holt@reqres.in\",\n  \"password\": \"cityslicka\"\n}";
        Response response = given().spec(RequestSpecFactory.json())
                .body(payload)
                .post(Routes.LOGIN)
                .then().extract().response();

        response.then().statusCode(200);
        assertThat(response.jsonPath().getString("token"), not(isEmptyOrNullString()));
    }

    @Test(description = "Authentication: invalid credentials return 400")
    public void testInvalidLogin() {
        String payload = "{\n  \"email\": \"eve.holt@reqres.in\"\n}"; // missing password
        Response response = given().spec(RequestSpecFactory.json())
                .body(payload)
                .post(Routes.LOGIN)
                .then().extract().response();

        response.then().statusCode(400);
        assertThat(response.jsonPath().getString("error"), containsString("Missing"));
    }
}


