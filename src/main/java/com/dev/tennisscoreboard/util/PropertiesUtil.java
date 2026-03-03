package com.dev.tennisscoreboard.util;

import com.dev.tennisscoreboard.exception.DataBaseConnectionException;
import lombok.experimental.UtilityClass;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@UtilityClass
public class PropertiesUtil {
    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream resourceAsStream = PropertiesUtil.class.getClassLoader().getResourceAsStream("application.properties")) {
            PROPERTIES.load(resourceAsStream);
        } catch (FileNotFoundException e) {
            throw new DataBaseConnectionException("File 'application.properties' not found", e);
        } catch (IOException e) {
            throw new DataBaseConnectionException("Error reading file 'application.properties'", e);
        }
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}
