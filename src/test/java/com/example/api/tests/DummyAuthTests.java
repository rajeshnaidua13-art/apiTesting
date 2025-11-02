package com.example.api.tests;

import com.example.api.base.BaseTest;
import com.example.api.models.auth.DummyLoginRequest;
import com.example.api.services.DummyAuthService;
import com.example.api.utils.JsonDataReader;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class DummyAuthTests extends BaseTest {
    private DummyAuthService authService;

    @BeforeClass(alwaysRun = true)
    public void init() {
        authService = new DummyAuthService();
        String baseUri = io.restassured.RestAssured.baseURI;
        if (baseUri == null || !baseUri.contains("dummyjson.com")) {
            throw new SkipException("Run with -Denv=dummy to execute DummyAuthTests");
        }
    }

    @Test(description = "DummyJSON login: valid credentials should return token and match schema")
    public void testValidLogin() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/dummy-auth.json");
        Map<String, Object> valid = (Map<String, Object>) data.get("valid");
        DummyLoginRequest body = new DummyLoginRequest(valid.get("username").toString(), valid.get("password").toString());

        Response response = authService.login(body);
        response.then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/dummy-login-schema.json"));

        assertThat(response.jsonPath().getString("token"), not(isEmptyOrNullString()));
        assertThat(response.time(), lessThan(5000L));
    }

    @Test(description = "DummyJSON login: invalid credentials should return 400")
    public void testInvalidLogin() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/dummy-auth.json");
        Map<String, Object> invalid = (Map<String, Object>) data.get("invalid");
        DummyLoginRequest body = new DummyLoginRequest(invalid.get("username").toString(), invalid.get("password").toString());

        Response response = authService.login(body);
        response.then().statusCode(400);
        assertThat(response.jsonPath().getString("message"), anyOf(containsString("Invalid"), notNullValue()));
    }
}


