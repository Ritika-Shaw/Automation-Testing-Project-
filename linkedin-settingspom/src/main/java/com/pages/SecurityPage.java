package com.pages;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class SecurityPage extends BasePage {

//---------------------------------OBJECT RESPOSITORY------------------------------//
	@FindBy(linkText = "Sign in & security")
	WebElement signInObj;

	@FindBy(linkText = "Passkeys")
	WebElement passkeyObj;

	@FindBy(xpath = "//button[@data-control-name=\"settings_passkey-add-passkey\"]")
	WebElement createpasskeyObj;

	@FindBy(xpath = "//input[@type=\"password\"]")
	WebElement enterpasswordObj;

	@FindBy(linkText = "Forgot password")
	WebElement forgetpasswordObj;

//CONSTRUCTOR

	public SecurityPage(WebDriver driver) {
		super(driver);
	}

//-----------------------------------METHODS-------------------------------------------//

	public void securityclickMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		ArrayList<String> handles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(handles.get(1));
		signInObj.click();
	}

	// VERIFY THAT USER IS ON THE SAME PAGE
	public void securityPageVerify() {
		String expected = "Sign in & security";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}
	}

	public void passkeyMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		passkeyObj.click();
	}

	public void createpasskeyMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		createpasskeyObj.click();
	}

	public void enterpasswordMethod(String password) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		enterpasswordObj.sendKeys(password);
	}

	public void forgetpasswordMethod() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		forgetpasswordObj.click();
	}

}
