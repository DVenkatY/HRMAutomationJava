package com.orange.automation.utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Reads test-data rows keyed by test method name from testdata.csv. */
public class CsvDataReader {

    private static final Logger logger = LogManager.getLogger(CsvDataReader.class);

    /**
     * Finds a row whose method name matches the supplied test method name.
     *
     * @param methodName reflected TestNG method name
     * @return mapped field names and values for the test method
     * @throws IOException if the CSV cannot be read
     * @throws IllegalArgumentException if no matching row exists
     */
    public Map<String, String> readDataByMethodName(String methodName) throws IOException {
        Path csvPath = Paths.get(System.getProperty("user.dir"), "testdata.csv");

        try (BufferedReader reader = Files.newBufferedReader(csvPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] columns = line.split("\\t", -1);
                if (columns.length == 0) {
                    continue;
                }

                if (normalizeMethodName(columns[0]).equals(normalizeMethodName(methodName))) {
                    Map<String, String> testData = new LinkedHashMap<>();
                    for (int i = 1; i < columns.length; i++) {
                        int separatorIndex = columns[i].indexOf('|');
                        if (separatorIndex < 0) {
                            continue;
                        }

                        String fieldName = columns[i].substring(0, separatorIndex).trim();
                        String value = columns[i].substring(separatorIndex + 1).trim();
                        testData.put(fieldName, value);
                    }

                    if (testData.containsKey("Emp Id") && !testData.containsKey("Employee Id")) {
                        testData.put("Employee Id", testData.get("Emp Id"));
                    }

                    logger.info("Test data loaded for method {} from {}", methodName, csvPath);
                    return testData;
                }
            }
        }

        throw new IllegalArgumentException("No test data found in " + csvPath + " for method: " + methodName);
    }

    private String normalizeMethodName(String methodName) {
        return methodName.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
    }
}
