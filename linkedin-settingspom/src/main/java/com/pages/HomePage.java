package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class HomePage extends BasePage {

//---------------------------OBJECT RESPOSITORY--------------------------------------//

	@FindBy(xpath = "//span[@title='Notifications']")
	WebElement notifiObj;

	@FindBy(xpath = "//a[@class='ember-view link-without-visited-state t-14 t-bold']")
	WebElement settingsObj;

//CONSTRUCTOR

	public HomePage(WebDriver driver) {
		super(driver);
	}

//----------------------------METHODS----------------------------------------------------//

//VERIFY THAT USER IS ON THE SAME PAGE	
	public void homepageVerify() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		String expected = "(1) Feed | LinkedIn";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
			System.out.println("passed");
		} else {
			Assert.assertFalse(false);
		}
	}

	public void notifiMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		notifiObj.click();
	}

	public SettingsPage settingsMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		settingsObj.click();
		SettingsPage settingPage = new SettingsPage(driver);
		return settingPage;
	}

}
