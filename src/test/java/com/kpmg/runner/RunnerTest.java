package com.kpmg.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/feature/Login.feature"}
		,glue = {"com.kpmg.steps"}
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

}
