package com.automation.utils;

/**
 * Common utility class for scenario-wide property storage and retrieval.
 * Use this for memorizing and accessing values between steps.
 */
public class CommonUtilityTest {

    /**
     * Example method demonstrating how to use ConfigMemory to memorize and retrieve values.
     */
    public static void exampleUsage() {
        // Memorize a value
        ConfigMemory.setProperty("testKey", "testValue");
        System.out.println("Value set for 'testKey': testValue");

        // Retrieve the value later in the scenario
        Object value = ConfigMemory.getProperty("testKey");
        System.out.println("Value retrieved for 'testKey': " + value);

        // Clear all properties (optional, e.g., at scenario end)
        ConfigMemory.clear();
        System.out.println("All properties cleared.");
    }
}
