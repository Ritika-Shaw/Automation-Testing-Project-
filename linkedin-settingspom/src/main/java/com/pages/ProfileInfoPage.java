package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ProfileInfoPage extends BasePage {

//------------------------------OBJECT REPOSITORY------------------------------------//

	@FindBy(xpath = "//a[@id='nameLocationAndIndustry']")
	WebElement updateprofileObj;

	@FindBy(xpath = "//button[@data-view-name=\"form-save-button\"]")
	WebElement saveObj;

//CONSTRUCTOR

	public ProfileInfoPage(WebDriver driver) {
		super(driver);
	}

//-----------------------------------METHODS-------------------------------------------//	

//VERIFY THAT USER IS ON THE SAME PAGE	
//-----------------------------------------
	public void updateProfileMethodPageVerify() {
		String expected = "Ritika Shaw | LinkedIn";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}
	}

	public void updateProfileMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		updateprofileObj.click();
	}

	public void saveClickMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		saveObj.click();
	}

}
