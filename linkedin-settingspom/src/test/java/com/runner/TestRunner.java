package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", glue = "com.stepdef", dryRun = false, monochrome = true,
tags="@negativeProfileInformation",
  plugin= {"pretty:target/pretty.txt", "junit:target/junitGit.xml",
  "json:target/jsonGit.json",
  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"} )

public class TestRunner {

}
