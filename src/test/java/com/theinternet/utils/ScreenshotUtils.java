package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import lombok.experimental.UtilityClass;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@UtilityClass
public class ScreenshotUtils {
    private final String SCREENSHOTS_DIR_PROPERTY = "screenshotsDir";
    private final String DEFAULT_SCREENSHOTS_DIR = "target/screenshots";
    private final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    public Path takeScreenshot(String name) {
        byte[] screenshot = AqualityServices.getBrowser().getScreenshot();
        Path file = Paths.get(System.getProperty(SCREENSHOTS_DIR_PROPERTY, DEFAULT_SCREENSHOTS_DIR),
                "%s_%s.png".formatted(name, LocalDateTime.now().format(TIMESTAMP))).toAbsolutePath();
        try {
            Files.createDirectories(file.getParent());
            Files.write(file, screenshot);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot save screenshot to " + file, e);
        }
        AqualityServices.getLogger().info("Screenshot saved: " + file);
        return file;
    }
}
