package com.kpmg.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = { "src/test/resources/feature" }
		, glue = { "com.kpmg.steps" }
// ,dryRun = true
		, plugin = { "html:target/cucumber-report.html" }
		, tags = "@valid"
				)

public class RunnerTest extends AbstractTestNGCucumberTests {

}
