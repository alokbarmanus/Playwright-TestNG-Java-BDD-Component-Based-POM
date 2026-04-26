package com.automation.hooks;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;

public class SuiteHooks {
    
    @BeforeAll(order = 0)
    public static void beforeAll() {
        // Example: DB seeding or global setup
        System.out.println("[SuiteHooks] Global suite setup: DB seeding or other setup");
        // TODO: Add DB seeding logic here
    }

    @AfterAll(order = 0)
    public static void afterAll() {
        // Example: DB cleanup or global teardown
        System.out.println("[SuiteHooks] Global suite teardown: DB cleanup or other teardown");
        // TODO: Add DB cleanup logic here
    }
}
