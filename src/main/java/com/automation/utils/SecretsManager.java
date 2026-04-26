package com.automation.utils;

/**
 * Utility for loading secrets from environment variables or a secrets file.
 * Example usage: SecretsManager.getSecret("MY_SECRET_KEY")
 */
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SecretsManager {
    private static final String SECRETS_FILE = "src/test/resources/secrets.properties";
    private static Properties secrets;

    static {
        secrets = new Properties();
        try (FileInputStream fis = new FileInputStream(SECRETS_FILE)) {
            secrets.load(fis);
        } catch (IOException e) {
            // File is optional; ignore if not present
        }
    }

    /**
     * Get a secret value by key. Checks environment variables first, then secrets file.
     * @param key Secret key
     * @return Secret value or null if not found
     */
    public static String getSecret(String key) {
        String env = System.getenv(key);
        if (env != null) return env;
        return secrets.getProperty(key);
    }
}
