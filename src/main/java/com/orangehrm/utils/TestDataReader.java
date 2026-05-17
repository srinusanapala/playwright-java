package com.orangehrm.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TestDataReader {
    private static final Gson GSON = new Gson();

    private TestDataReader() {
    }

    public static Object[][] records(String fileName, String nodeName) {
        if (fileName.endsWith(".xlsx")) {
            return excelRecords(fileName, nodeName);
        }
        return jsonRecords(fileName, nodeName);
    }

    public static Object[][] jsonRecords(String fileName, String nodeName) {
        String path = "testdata/" + fileName;
        try (Reader reader = new InputStreamReader(requiredResource(path), StandardCharsets.UTF_8)) {
            Type type = new TypeToken<Map<String, List<Map<String, String>>>>() { }.getType();
            Map<String, List<Map<String, String>>> data = GSON.fromJson(reader, type);
            return toDataProvider(data.getOrDefault(nodeName, Collections.emptyList()));
        } catch (Exception e) {
            throw new IllegalStateException("Unable to read test data: " + path + " node: " + nodeName, e);
        }
    }

    public static Object[][] excelRecords(String fileName, String sheetName) {
        String path = "testdata/" + fileName;
        try (InputStream stream = requiredResource(path); Workbook workbook = WorkbookFactory.create(stream)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Excel sheet not found: " + sheetName);
            }
            DataFormatter formatter = new DataFormatter();
            Row headerRow = sheet.getRow(sheet.getFirstRowNum());
            if (headerRow == null) {
                return new Object[0][0];
            }
            List<String> headers = headers(headerRow, formatter);
            List<Map<String, String>> records = new ArrayList<>();
            for (int rowIndex = sheet.getFirstRowNum() + 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) {
                    continue;
                }
                Map<String, String> record = new LinkedHashMap<>();
                boolean hasData = false;
                for (int cellIndex = 0; cellIndex < headers.size(); cellIndex++) {
                    String value = formatter.formatCellValue(row.getCell(cellIndex)).trim();
                    record.put(headers.get(cellIndex), value);
                    hasData = hasData || !value.isBlank();
                }
                if (hasData) {
                    records.add(record);
                }
            }
            return toDataProvider(records);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to read Excel test data: " + path + " sheet: " + sheetName, e);
        }
    }

    private static List<String> headers(Row headerRow, DataFormatter formatter) {
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            String header = formatter.formatCellValue(cell).trim();
            if (!header.isBlank()) {
                headers.add(header);
            }
        }
        return headers;
    }

    private static Object[][] toDataProvider(List<Map<String, String>> records) {
        Object[][] result = new Object[records.size()][1];
        for (int i = 0; i < records.size(); i++) {
            result[i][0] = records.get(i);
        }
        return result;
    }

    private static InputStream requiredResource(String path) {
        InputStream stream = TestDataReader.class.getClassLoader().getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalStateException("Test data file not found: " + path);
        }
        return stream;
    }
}
