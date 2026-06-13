package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
        features = "src/test/resources/features",
        glue = "com.saucedemo.step_definitions",
        plugin = {"pretty","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}


        )
public class Runner extends AbstractTestNGCucumberTests {
}
