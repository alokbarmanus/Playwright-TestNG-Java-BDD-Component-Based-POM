package com.automation.utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for storing and retrieving scenario-specific properties.
 */
public class ConfigMemory {
    private static final ThreadLocal<Map<String, Object>> memory = ThreadLocal.withInitial(HashMap::new);

    /**
     * Stores a value with the given key for the current scenario/thread.
     * @param key   the property key
     * @param value the value to store
     */
    public static void setProperty(String key, Object value) {
        memory.get().put(key, value);
    }

    /**
     * Retrieves a value by key for the current scenario/thread.
     * @param key the property key
     * @return the stored value, or null if not found
     */
    public static Object getProperty(String key) {
        return memory.get().get(key);
    }

    /**
     * Clears all properties for the current scenario/thread.
     * Call this at the end of a scenario if needed.
     */
    public static void clear() {
        memory.get().clear();
    }
}
