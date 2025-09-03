package com.orangehrm.automation.properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to load environment specific configuration.  It exposes
 * convenience methods for each supported environment.  Properties are
 * stored under src/test/resources/config and include keys such as
 * baseUrl.  The caller is responsible for choosing the correct
 * environment based on a system property (ENVIRONMENT) and assigning
 * the returned Properties object to the global test context.
 */
public class ReadPropertiesFile {

    private static final String PRODUCTION_CONFIG_PATH =
            System.getProperty("user.dir") + "/src/test/resources/config/orangehrm-production-config.properties";
    private static final String STAGING_CONFIG_PATH =
            System.getProperty("user.dir") + "/src/test/resources/config/orangehrm-staging-config.properties";

    /**
     * Loads properties for the Production environment.
     *
     * @return properties loaded from the production configuration file
     * @throws IOException if the file cannot be read
     */
    public static Properties loadProductionProperties() throws IOException {
        return loadPropertiesFromFile(PRODUCTION_CONFIG_PATH);
    }

    /**
     * Loads properties for the Staging environment.
     *
     * @return properties loaded from the staging configuration file
     * @throws IOException if the file cannot be read
     */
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