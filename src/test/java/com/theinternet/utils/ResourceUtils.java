package com.theinternet.utils;

import lombok.experimental.UtilityClass;

import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Loads files from the test classpath (src/test/resources), independent of the working directory.
 */
@UtilityClass
public class ResourceUtils {

    public InputStream openResource(String resourcePath) {
        InputStream stream = ResourceUtils.class.getClassLoader().getResourceAsStream(resourcePath);
        if (stream == null) {
            throw new IllegalArgumentException("Resource not found on the classpath: " + resourcePath);
        }
        return stream;
    }

    /**
     * @return absolute path of a resource file, e.g. to upload it through a file input.
     */
    public Path getResourceFile(String resourcePath) {
        URL url = ResourceUtils.class.getClassLoader().getResource(resourcePath);
        if (url == null) {
            throw new IllegalArgumentException("Resource not found on the classpath: " + resourcePath);
        }
        try {
            return Paths.get(url.toURI()).toAbsolutePath();
        } catch (URISyntaxException e) {
            throw new IllegalStateException("Invalid resource URI: " + url, e);
        }
    }
}