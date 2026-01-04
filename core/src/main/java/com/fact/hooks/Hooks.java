package com.fact.hooks;

import com.fact.base.TestContext;
import com.fact.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {
        context.setScenario(scenario);
    }

    @After
    public void afterScenario() {
        DriverManager.quitDriver(context);
    }
}