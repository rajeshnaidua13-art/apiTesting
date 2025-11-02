package com.example.api.specs;

import com.example.api.config.ConfigManager;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public final class ResponseSpecFactory {
    private static ResponseSpecification successSpec;

    private ResponseSpecFactory() {}

    public static ResponseSpecification success() {
        if (successSpec == null) {
            successSpec = new ResponseSpecBuilder()
                    .expectResponseTime(lessThan(ConfigManager.getTimeoutSeconds() * 1000L))
                    .build();
        }
        return successSpec;
    }
}


