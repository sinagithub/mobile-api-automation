package com.qa.project.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class JsonReader {

    private static JsonNode jsonNode;
    private static String env;

    private static void load() {

        try {
            env = ConfigReader.get("env");
            ObjectMapper mapper = new ObjectMapper();
            InputStream inputStream = JsonReader.class.getClassLoader().getResourceAsStream("environments.json");
            jsonNode = mapper.readTree(inputStream).get(env);


        } catch (Exception e) {
            throw new IllegalStateException("environments.json not found");
        }
    }


    private static JsonNode jsonRoot() {
        if (jsonNode == null) {
            load();
        }
        return jsonNode;
    }

    public static String getJsonNodeString(String path) {
        return jsonRoot().at(path).asText();
    }
}
