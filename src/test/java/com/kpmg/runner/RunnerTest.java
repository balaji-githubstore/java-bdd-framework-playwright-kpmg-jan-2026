package com.kpmg.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/feature"}
		,glue = {"com.kpmg.steps","com.kpmg.base"}
//		,dryRun = true
//		,publish = true
		,plugin = {"html:target/cucumber-report.html","pretty"}
		,tags = "@valid"
		)

public class RunnerTest extends AbstractTestNGCucumberTests {

}
