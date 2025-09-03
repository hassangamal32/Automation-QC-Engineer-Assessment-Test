package com.orangehrm.automation.tests.adminusercrud;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for the Admin user CRUD feature.  This class binds
 * together the feature file, step definitions and hooks that live in
 * the same package hierarchy.  It delegates test execution to the
 * Cucumber TestNG adapter.
 */
@CucumberOptions(
        features = "src/test/java/com/orangehrm/automation/tests/adminusercrud/AdminUserCRUD.feature",
        glue = {"com.orangehrm.automation.tests"},
        plugin = {"pretty", "summary"},
        monochrome = true
)
public class AdminUserCRUDRunner extends AbstractTestNGCucumberTests {
    // no additional code required
}
