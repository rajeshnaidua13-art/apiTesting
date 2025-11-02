package com.example.api.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class CsvDataReader {
    private CsvDataReader() {}

    public static List<Map<String, String>> read(String classpathResource) {
        try (InputStream in = CsvDataReader.class.getClassLoader().getResourceAsStream(classpathResource)) {
            if (in == null) throw new IllegalArgumentException("No such resource: " + classpathResource);
            try (CSVParser parser = CSVFormat.DEFAULT
                    .builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .build()
                    .parse(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                List<Map<String, String>> rows = new ArrayList<>();
                for (CSVRecord record : parser) {
                    rows.add(record.toMap());
                }
                return rows;
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read csv: " + classpathResource, e);
        }
    }
}


