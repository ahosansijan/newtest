package com.theinternet.utils;

import com.theinternet.models.TestData;
import com.theinternet.models.UserData;
import lombok.experimental.UtilityClass;

import java.nio.file.Path;

@UtilityClass
public class TestDataReader {
    private final String TEST_DATA_PATH = "testdata/";
    private final String USER_DATA_FILE = TEST_DATA_PATH + "userData.json";
    private final String TEST_DATA_FILE = TEST_DATA_PATH + "testData.json";

    public UserData getUserData() {
        return JsonUtils.deserializeJson(USER_DATA_FILE, UserData.class);
    }

    public TestData getTestData() {
        return JsonUtils.deserializeJson(TEST_DATA_FILE, TestData.class);
    }

    /**
     * @return absolute path of a file stored in the testdata folder.
     */
    public Path getTestDataFile(String fileName) {
        return ResourceUtils.getResourceFile(TEST_DATA_PATH + fileName);
    }
}
