package com.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.pages.DisplayModePage;
import com.pages.HomePage;
import com.pages.JobNotificationPage;
import com.pages.ProfileInfoPage;
import com.pages.SecurityPage;
import com.pages.SettingsPage;
import com.pages.SignInPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public WebDriver driver;
	
	SignInPage signIn;
	HomePage homePage;
	DisplayModePage displayModePage;
	JobNotificationPage jobnotificationPage;
	SettingsPage settingsPage;
	ProfileInfoPage profileinfoPage;
	SecurityPage securityPage;
	//@BeforeMethod

	//@Parameters({"browserName"})
	public SignInPage initT(@Optional("chrome")String browserName)
	{
	System.out.println("Inside before suite-BaseTest");
	switch(browserName.toLowerCase()) 
	{
	case "edge":
		
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
		driver.get("https://in.linkedin.com/");
		driver.manage().window().maximize();
		signIn= new SignInPage(driver);
		return signIn;
		
	case "chrome":
		
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://in.linkedin.com/");
		driver.manage().window().maximize();
		signIn= new SignInPage(driver);
	   return signIn;
	}
	return null;	
	}
	
	
}
