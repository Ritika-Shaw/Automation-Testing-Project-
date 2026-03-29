package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignInPage extends BasePage{

//----------------------------OBJECT REPOSITORY---------------------------------------//
	
	@FindBy(id="username") 
	WebElement  unameObj;
	
	@FindBy(id="password") 
	WebElement pwdObj;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement submitBtn;
    	
//CONSTRUCTOR	
	
	public SignInPage(WebDriver driver) {
		super(driver);
		
	}
	

//----------------------------------METHODS-------------------------------------------------//
//User SignIn
	
	public void setUname(String uname)
	{
	    unameObj.sendKeys(uname);
	}
	
	public void setPwd(String pwd)
	{
		pwdObj.sendKeys(pwd);
	}
	
	
	public HomePage clickSubmitBtn() 
	{  
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
	    submitBtn.click();
		HomePage homePage=new HomePage(driver);
		return homePage;
	}
}
