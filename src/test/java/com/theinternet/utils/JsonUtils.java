package com.theinternet.utils;

import com.google.gson.Gson;
import lombok.experimental.UtilityClass;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

@UtilityClass
public class JsonUtils {
    private final String JSON_READ_ERROR_MSG = "Could not read JSON resource '%s'";
    private final Gson GSON = new Gson();

    /**
     * Deserializes a JSON file from the test classpath, e.g. "testdata/userData.json".
     */
    public <T> T deserializeJson(String resourcePath, Class<T> tClass) {
        try (Reader reader = new InputStreamReader(ResourceUtils.openResource(resourcePath), StandardCharsets.UTF_8)) {
            return GSON.fromJson(reader, tClass);
        } catch (IOException e) {
            throw new UncheckedIOException(JSON_READ_ERROR_MSG.formatted(resourcePath), e);
        }
    }
}
