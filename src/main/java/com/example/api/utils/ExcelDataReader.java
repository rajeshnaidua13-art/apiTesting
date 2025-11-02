package com.example.api.utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public final class ExcelDataReader {
    private ExcelDataReader() {}

    public static List<Map<String, String>> readSheet(String classpathXlsx, String sheetName) {
        try (InputStream in = ExcelDataReader.class.getClassLoader().getResourceAsStream(classpathXlsx)) {
            if (in == null) throw new IllegalArgumentException("No such resource: " + classpathXlsx);
            try (Workbook workbook = new XSSFWorkbook(in)) {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) throw new IllegalArgumentException("No such sheet: " + sheetName);
                Iterator<Row> iterator = sheet.iterator();
                if (!iterator.hasNext()) return Collections.emptyList();
                Row headerRow = iterator.next();
                List<String> headers = new ArrayList<>();
                headerRow.forEach(cell -> headers.add(cell.getStringCellValue()));

                List<Map<String, String>> rows = new ArrayList<>();
                while (iterator.hasNext()) {
                    Row row = iterator.next();
                    Map<String, String> map = new LinkedHashMap<>();
                    for (int i = 0; i < headers.size(); i++) {
                        String key = headers.get(i);
                        String val = row.getCell(i) == null ? null : row.getCell(i).toString();
                        map.put(key, val);
                    }
                    rows.add(map);
                }
                return rows;
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read excel: " + classpathXlsx, e);
        }
    }
}


