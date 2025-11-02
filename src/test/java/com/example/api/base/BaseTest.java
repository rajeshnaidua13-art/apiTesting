package com.example.api.base;

import com.example.api.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.PrintStream;

public class BaseTest {
    private PrintStream logStream;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = ConfigManager.getBaseUrl();
        RestAssured.config = RestAssured.config().logConfig(LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails());
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        // reserved for cleanup if needed
    }
}


