package com.automation.utils;

import java.util.regex.Pattern;

/**
 * Utility class for masking sensitive data in logs and reports.
 * Supports masking passwords, tokens, emails, and custom patterns.
 */
public class LogUtils {
    // Default mask string
    private static final String MASK = "******";

    // Regex patterns for common sensitive data
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("(?i)(password\\s*[:=]\\s*)([^\\s'\"]+)");
    private static final Pattern TOKEN_PATTERN = Pattern.compile("(?i)(token\\s*[:=]\\s*)([^\\s'\"]+)");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("([a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+)");

    /**
     * Masks sensitive data in the input string using default patterns.
     *
     * @param input The input string (log or report message)
     * @return The masked string
     */
    public static String maskSensitiveData(String input) {
        if (input == null) return null;
        String masked = PASSWORD_PATTERN.matcher(input).replaceAll("$1" + MASK);
        masked = TOKEN_PATTERN.matcher(masked).replaceAll("$1" + MASK);
        masked = EMAIL_PATTERN.matcher(masked).replaceAll(MASK);
        return masked;
    }

    /**
     * Masks a value if the key is considered sensitive.
     *
     * @param key   The key (e.g., "password", "token")
     * @param value The value to mask
     * @return Masked value if key is sensitive, else original value
     */
    public static String maskIfSensitive(String key, String value) {
        if (key == null) return value;
        String lower = key.toLowerCase();
        if (lower.contains("password") || lower.contains("token") || lower.contains("secret")) {
            return MASK;
        }
        return value;
    }
}
