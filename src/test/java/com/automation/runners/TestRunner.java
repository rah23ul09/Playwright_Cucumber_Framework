package com.automation.runners;

import io.cucumber.junit.CucumberOptions;

@CucumberOptions(
        features = "src/main/java/com/automation/features",
        glue = {"com.automation.stepdefinitions", "com.automation.hooks"},
        plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
        monochrome = true,
        tags = "@smoke or @apiui"
)
public class TestRunner {
}
