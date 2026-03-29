package com.runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features",glue = "com.copySettingsStepDef",

//use to remove boxes and able to read special character in reports

		monochrome = true,

  plugin ={"pretty:target/pretty.txt",
  
  "junit:target/juintGit.xml",
  
  "json:target/jsonGit.json",
  
  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})

public class ParallelTestRunner extends AbstractTestNGCucumberTests {

	/*@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios()
	{

		return super.scenarios();

	}*/
}
