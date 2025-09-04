package com.orangehrm.automation.properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class ReadPropertiesFile {

    private static final String PRODUCTION_CONFIG_PATH =
            System.getProperty("user.dir") + "/src/test/resources/config/orangehrm-production-config.properties";
    private static final String STAGING_CONFIG_PATH =
            System.getProperty("user.dir") + "/src/test/resources/config/orangehrm-staging-config.properties";


    public static Properties loadProductionProperties() throws IOException {
        return loadPropertiesFromFile(PRODUCTION_CONFIG_PATH);
    }


    public static Properties loadStagingProperties() throws IOException {
        return loadPropertiesFromFile(STAGING_CONFIG_PATH);
    }

    private static Properties loadPropertiesFromFile(String path) throws IOException {
        Properties configProperties = new Properties();
        try (FileInputStream fis = new FileInputStream(path)) {
            configProperties.load(fis);
        }
        return configProperties;
    }
}