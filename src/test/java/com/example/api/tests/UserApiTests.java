package com.example.api.tests;

import com.example.api.base.BaseTest;
import com.example.api.data.DataFactory;
import com.example.api.models.user.CreateUserRequest;
import com.example.api.models.user.UpdateUserRequest;
import com.example.api.services.UserService;
import com.example.api.utils.CsvDataReader;
import com.example.api.utils.JsonDataReader;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserApiTests extends BaseTest {
    private UserService userService;

    @BeforeClass(alwaysRun = true)
    public void init() {
        userService = new UserService();
    }

    @Test(description = "GET: list users and validate schema, headers, timing")
    public void testListUsers() {
        Response response = userService.listUsers(2);

        response.then()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/user-list-schema.json"));
        assertThat("response time", response.time(), lessThan(5000L));
        assertThat(response.jsonPath().getList("data"), is(not(empty())));
    }

    @Test(description = "GET: single user by id")
    public void testGetUserById() {
        Response response = userService.getUserById(2);
        response.then().statusCode(200);
        assertThat(response.jsonPath().getInt("data.id"), is(2));
        assertThat(response.jsonPath().getString("data.email"), containsString("@"));
    }

    @DataProvider(name = "csvUsers")
    public Object[][] csvUsers() {
        List<Map<String, String>> rows = CsvDataReader.read("testdata/users.csv");
        return rows.stream().map(r -> new Object[]{ r.get("name"), r.get("job") }).toArray(Object[][]::new);
    }

    @Test(dataProvider = "csvUsers", description = "POST: create user with CSV data")
    public void testCreateUserCsv(String name, String job) {
        CreateUserRequest body = new CreateUserRequest(name, job);
        Response response = userService.createUser(body);
        response.then().statusCode(201);
        assertThat(response.jsonPath().getString("name"), is(name));
        assertThat(response.jsonPath().getString("job"), is(job));
    }

    @Test(description = "POST/PUT/PATCH/DELETE: full CRUD flow with dynamic data")
    public void testCrudFlow() {
        // Create
        CreateUserRequest create = DataFactory.randomCreateUser();
        Response created = userService.createUser(create);
        created.then().statusCode(201);
        String createdId = created.jsonPath().getString("id");
        assertThat(createdId, not(isEmptyOrNullString()));

        // PUT update
        UpdateUserRequest update = DataFactory.randomUpdateUser();
        Response putRes = userService.updateUserPut(Integer.parseInt(createdId), update);
        putRes.then().statusCode(anyOf(is(200), is(201)));

        // PATCH update
        Response patchRes = userService.updateUserPatch(Integer.parseInt(createdId), update);
        patchRes.then().statusCode(anyOf(is(200), is(201)));

        // DELETE
        Response delRes = userService.deleteUser(Integer.parseInt(createdId));
        delRes.then().statusCode(204);
    }

    @Test(description = "POST: create user with JSON data")
    public void testCreateUserFromJson() {
        Map<String, Object> data = JsonDataReader.readAsMap("testdata/users.json");
        Map<String, Object> valid = (Map<String, Object>) data.get("validUser");
        CreateUserRequest body = new CreateUserRequest(valid.get("name").toString(), valid.get("job").toString());
        Response response = userService.createUser(body);
        response.then().statusCode(201);
    }
}


