package com.kpmg.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/feature"}
		,glue = {"com.kpmg.steps"}
		//,dryRun = true
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

}
