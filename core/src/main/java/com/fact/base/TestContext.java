package com.fact.base;

import io.cucumber.java.Scenario;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Scenario-scoped context shared across step definitions.
 * A new instance is created automatically for each scenario by Cucumber.
 */
@Getter
@Setter
public class TestContext {

    private WebDriver driver;
    private RequestSpecification requestSpec;
    private Response apiResponse;
    private Scenario scenario;
    private final Map<String, Object> scenarioData = new HashMap<>();
}