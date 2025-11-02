package com.example.api.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {}

    public static Map<String, Object> readAsMap(String classpathResource) {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream(classpathResource)) {
            if (in == null) throw new IllegalArgumentException("No such resource: " + classpathResource);
            return MAPPER.readValue(in, new TypeReference<>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to read json: " + classpathResource, e);
        }
    }
}


