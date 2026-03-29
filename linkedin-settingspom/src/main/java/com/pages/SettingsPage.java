package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SettingsPage extends BasePage {

////CONSTRUCTOR

	public SettingsPage(WebDriver driver) {
		super(driver);
	}

//-------------------------------METHODS-----------------------------------------------//

//VERIFY THAT USER IS ON THE SAME PAGE	
	public void settingsPageVerify() {
		String expected = "Notifications";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}

	}

	public JobNotificationPage jobNotificationPageBtn() {
		JobNotificationPage jobPage = new JobNotificationPage(driver);
		return jobPage;
	}

}
