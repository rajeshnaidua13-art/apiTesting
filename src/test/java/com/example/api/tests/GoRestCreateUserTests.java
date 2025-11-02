package com.example.api.tests;

import com.example.api.base.BaseTest;
import com.example.api.models.user.GoRestCreateUserRequest;
import com.example.api.services.GoRestUserService;
import com.example.api.utils.CsvDataReader;
import com.example.api.utils.JsonDataReader;
import io.restassured.response.Response;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.*;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class GoRestCreateUserTests extends BaseTest {
    private GoRestUserService userService;

    @BeforeClass(alwaysRun = true)
    public void init() {
        userService = new GoRestUserService();
        String baseUri = io.restassured.RestAssured.baseURI;
        if (baseUri == null || !baseUri.contains("gorest.co.in")) {
            throw new SkipException("Run with -Denv=gorest to execute GoRestCreateUserTests");
        }
    }

    @Test(description = "Create user with valid JSON data")
    public void testCreateUserWithJsonData() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/gorest-users.json");
        Map<String, Object> validUser = (Map<String, Object>) data.get("validUser1");
        
        GoRestCreateUserRequest body = new GoRestCreateUserRequest(
            validUser.get("name").toString(),
            validUser.get("gender").toString(),
            validUser.get("email").toString(),
            validUser.get("status").toString()
        );

        Response response = userService.createUser(body);
        response.then()
                .statusCode(201)
                .header("Content-Type", containsString("application/json"));

        assertThat(response.jsonPath().getString("name"), is(validUser.get("name")));
        assertThat(response.jsonPath().getString("gender"), is(validUser.get("gender")));
        assertThat(response.jsonPath().getString("email"), is(validUser.get("email")));
        assertThat(response.jsonPath().getString("status"), is(validUser.get("status")));
        assertThat(response.jsonPath().getInt("id"), greaterThan(0));
    }

    @DataProvider(name = "csvUsers")
    public Object[][] csvUsers() {
        List<Map<String, String>> rows = CsvDataReader.read("testdata/gorest-users.csv");
        return rows.stream()
                .map(r -> new Object[]{ 
                    r.get("name"), 
                    r.get("gender"), 
                    r.get("email"), 
                    r.get("status") 
                })
                .toArray(Object[][]::new);
    }

    @Test(dataProvider = "csvUsers", description = "Create user with CSV data")
    public void testCreateUserWithCsvData(String name, String gender, String email, String status) {
        GoRestCreateUserRequest body = new GoRestCreateUserRequest(name, gender, email, status);
        Response response = userService.createUser(body);
        
        response.then()
                .statusCode(201)
                .header("Content-Type", containsString("application/json"));

        assertThat(response.jsonPath().getString("name"), is(name));
        assertThat(response.jsonPath().getString("gender"), is(gender));
        assertThat(response.jsonPath().getString("email"), is(email));
        assertThat(response.jsonPath().getString("status"), is(status));
        assertThat(response.jsonPath().getInt("id"), greaterThan(0));
    }

    @Test(description = "Create user with invalid data - missing required email field")
    public void testCreateUserWithMissingEmail() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/gorest-users.json");
        Map<String, Object> invalidUser = (Map<String, Object>) data.get("invalidUserMissingEmail");
        
        GoRestCreateUserRequest body = new GoRestCreateUserRequest(
            invalidUser.get("name").toString(),
            invalidUser.get("gender").toString(),
            null,
            invalidUser.get("status").toString()
        );

        Response response = userService.createUser(body);
        response.then().statusCode(422);
        
        // GoRest returns validation errors
        assertThat(response.jsonPath().get("field"), notNullValue());
    }

    @Test(description = "Create user with invalid data - invalid gender value")
    public void testCreateUserWithInvalidGender() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/gorest-users.json");
        Map<String, Object> invalidUser = (Map<String, Object>) data.get("invalidUserInvalidGender");
        
        GoRestCreateUserRequest body = new GoRestCreateUserRequest(
            invalidUser.get("name").toString(),
            invalidUser.get("gender").toString(),
            invalidUser.get("email").toString(),
            invalidUser.get("status").toString()
        );

        Response response = userService.createUser(body);
        response.then().statusCode(422);
        
        // GoRest returns validation errors
        assertThat(response.jsonPath().get("field"), notNullValue());
    }

    @Test(description = "Create user with invalid data - invalid status value")
    public void testCreateUserWithInvalidStatus() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/gorest-users.json");
        Map<String, Object> invalidUser = (Map<String, Object>) data.get("invalidUserInvalidStatus");
        
        GoRestCreateUserRequest body = new GoRestCreateUserRequest(
            invalidUser.get("name").toString(),
            invalidUser.get("gender").toString(),
            invalidUser.get("email").toString(),
            invalidUser.get("status").toString()
        );

        Response response = userService.createUser(body);
        response.then().statusCode(422);
        
        // GoRest returns validation errors
        assertThat(response.jsonPath().get("field"), notNullValue());
    }
}

