package com.orangehrm.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class TestDataReader {
    private static final Gson GSON = new Gson();

    private TestDataReader() {
    }

    public static Object[][] records(String fileName, String nodeName) {
        String path = "testdata/" + fileName;
        try (Reader reader = new InputStreamReader(requiredResource(path), StandardCharsets.UTF_8)) {
            Type type = new TypeToken<Map<String, List<Map<String, String>>>>() { }.getType();
            Map<String, List<Map<String, String>>> data = GSON.fromJson(reader, type);
            List<Map<String, String>> records = data.getOrDefault(nodeName, Collections.emptyList());
            Object[][] result = new Object[records.size()][1];
            for (int i = 0; i < records.size(); i++) {
                result[i][0] = records.get(i);
            }
            return result;
        } catch (Exception e) {
            throw new IllegalStateException("Unable to read test data: " + path + " node: " + nodeName, e);
        }
    }

    private static java.io.InputStream requiredResource(String path) {
        java.io.InputStream stream = TestDataReader.class.getClassLoader().getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalStateException("Test data file not found: " + path);
        }
        return stream;
    }
}
