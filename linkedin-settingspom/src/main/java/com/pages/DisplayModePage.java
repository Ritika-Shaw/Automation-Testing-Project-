package com.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class DisplayModePage extends BasePage {

//-----------------------------OBJECT RESPOSITORY------------------------------------//	

	@FindBy(linkText = "Account preferences")
	WebElement acntPreObj;

	@FindBy(linkText = "Dark mode")
	WebElement displayObj;

	@FindBy(xpath = "//div[@class='setting-radio__button']//input[@value='dark']")
	WebElement darkModeRadioObj;

	@FindBy(xpath = "//label[@id='theme__dark__label']")
	WebElement darkModeClickObj;

//CONSTRUCTOR

	public DisplayModePage(WebDriver driver) {
		super(driver);
	}

//-------------------------------------METHODS---------------------------------------//	

	public void acccountPreferenceMethods() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		ArrayList<String> handles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(handles.get(1));
		acntPreObj.click();
	}

	public void displayMethod() {
		displayObj.click();
	}

//VERIFY THAT USER IS ON THE SAME PAGE

	public void displayModePageVerify() {
		String expected = "Dark mode";
		String actual = driver.getTitle();
		if (expected.equals(actual)) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}
	}

	public void clickRadioButton() {
		darkModeClickObj.click();
	}

	/*
	 * public void clickRadioButton() {
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35)); Robot
	 * robot; try { robot = new Robot(); robot.delay(5000); robot.mouseMove(500,
	 * 400); robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
	 * robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK); } catch (AWTException e) {
	 * e.printStackTrace(); } }
	 */
}
