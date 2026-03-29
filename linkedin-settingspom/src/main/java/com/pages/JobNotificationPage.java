package com.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class JobNotificationPage extends BasePage {

///-----------------------------OBJECT RESPOSITORY-----------------------------------//

	@FindBy(linkText = "Searching for a job")
	WebElement jobNotificationObj;

	@FindBy(xpath = "//p[@class='toggle-label sans-16 t-black--light only-toggle-label']")
	WebElement jobviewObj;

//CONSTRUCTOR

	public JobNotificationPage(WebDriver driver) {
		super(driver);
	}

//----------------------------------METHODS-------------------------------------------------//

	public void jobNotificationMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		ArrayList<String> handles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(handles.get(1));
		jobNotificationObj.click();
	}

//VERIFY THAT USER IS ON THE SAME PAGE
//--------------------------------------------
	public void jobSearchPageVerify() {
		String expected = "Searching for a job";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}

	}

	public void onNotificationButton() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		jobviewObj.click();
	}

	public DisplayModePage displayModePageBtn() {
		DisplayModePage displayPage = new DisplayModePage(driver);
		return displayPage;
	}
}
