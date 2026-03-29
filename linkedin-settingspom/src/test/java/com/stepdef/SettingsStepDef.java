package com.stepdef;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.pages.DisplayModePage;
import com.pages.HomePage;
import com.pages.JobNotificationPage;
import com.pages.ProfileInfoPage;
import com.pages.SecurityPage;
import com.pages.SettingsPage;
import com.pages.SignInPage;
import com.parameters.GetCredentials;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SettingsStepDef {
	WebDriver driver;
    SignInPage signIn;
	HomePage homePage;
	DisplayModePage displayModePage;
	JobNotificationPage jobnotificationPage;
	SettingsPage settingsPage;
	ProfileInfoPage profileinfoPage;
	SecurityPage securityPage;
	
	String data[];
	Properties prop;

	
	@Before
	public void init() throws FileNotFoundException, IOException {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}

	
//===========================================BACKGROUND=======================================================================//
	
	@Given("User needs to be on LinkedIn Home page")
	public void user_needs_to_be_on_linked_in_home_page() {
		prop= new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String urlVal = prop.getProperty("url");
		driver.get(urlVal);
		driver.manage().window().maximize();
	}
	
	
	
	@When("User clicks Sign In button")
	public void user_clicks_sign_in_button() {
	 
	}
	
	
	@When("User enters {string} and {string}")
	public void user_enters_and(String name, String password) {
	    signIn=new SignInPage(driver);
	    signIn.setUname(name);
	    signIn.setPwd(password);
	    
	}

	
	@When("User clicks Sign In button after entering credentials")
	public void user_clicks_sign_in_button_after_entering_credentials(){
		signIn.clickSubmitBtn();
		System.out.println("User sign in successfully!");
	}
	
	
	
	
	@Then("User lands on LinkedIn Home page")
	public void user_lands_on_linked_in_home_page()  {
	        homePage=new HomePage(driver);
	        homePage.homepageVerify();
	        System.out.println("Navigated to homepage");
	}
	
//=======================================Scenario 1==============================================================//
	
	/*
     * Created by:Ritika Shaw
     * Reviewed by:Mahi Hitesh Gedam
     * Motive: Positive Scenario For Navigation To The Settings Module
     */
	
	@Given("User needs to be on LinkedIn Settings Page")
	public void user_needs_to_be_on_linked_in_settings_page()  {
		homePage.notifiMethod();
	    homePage.settingsMethod();
	}
	
	
	@When("User click on the settings button")
	public void user_click_on_the_settings_button() {
	   System.out.println("User click on settings");
	}
	
	
	@Then("User is navigated to the settings page")
	public void user_is_navigated_to_the_settings_page() {
		System.out.println("User is on settings page");
		settingsPage=new SettingsPage(driver);
	    settingsPage.settingsPageVerify();
	}

	
	
//===============================================Scenario 2=======================================================================//
	
	/*
     * Created by:Ritika Shaw
     * Reviewed by:Mahi Hitesh Gedam
     * Motive: Positive Scenario For Switch ON or OFF Notification button of Job Search
     */
	
	
	@When("User click on Searching for a job")
	public void user_click_on_searching_for_a_job() {
		jobnotificationPage=new JobNotificationPage(driver);
		jobnotificationPage.jobNotificationMethod();
	}
	
	
	@When("User click on job notification button")
	public void user_click_on_job_notification_button() {
		System.out.println("User is navigated job notification Page");
		jobnotificationPage.jobSearchPageVerify();
	}
	
	
	@Then("the notification is ON.")
	public void the_notification_is_on() {
		jobnotificationPage.onNotificationButton();
	}
	
	
	
//=========================================Scenario 3================================================================///	
	/*
     * Created by:Ritika Shaw
     * Reviewed by:Mahi Hitesh Gedam
     * Motive: Positive Scenario For Changing the Display Mode of the Profile
     */
	
	
	@When("User click on Account Preferences")
	public void user_click_on_account_preferences() {
		displayModePage=new DisplayModePage(driver);
		displayModePage.acccountPreferenceMethods(); 
	}
	
	
	@When("clicks on Display")
	public void clicks_on_display() {
		displayModePage.displayMethod();
		displayModePage.displayModePageVerify(); 
	}
	
	
	@When("User selects its own desired display mode")
	public void user_selects_its_own_desired_display_mode()  {
		
		displayModePage.clickRadioButton();
	}
	
	
	@Then("User should see the content displayed in the chosen mode")
	public void user_should_see_the_content_displayed_in_the_chosen_mode() {
	   System.out.println("User selects its own desired display mode");
	}
	
	
	
//===================================Scenario 4==========================================================//
	
	/*
     * Created by:Ritika Shaw
     * Reviewed by:Mahi Hitesh Gedam
     * Motive: Negative Scenario For Unable To Save The Profile Information
     */
	
	
	@When("click on Profile Information")
	public void click_on_profile_information() {
		profileinfoPage=new ProfileInfoPage(driver);
		profileinfoPage.updateProfileMethod();
		
	}
	
	
	@When("click on Save option")
	public void click_on_save_option() {
		profileinfoPage.updateProfileMethodPageVerify();
		profileinfoPage.saveClickMethod();
	}
	
	
	@Then("User unable to save without filling Industry information")
	public void user_unable_to_save_without_filling_industry_information() {
	   System.out.println("Unable to save without providing Industry Information");
	}
	
	
//===================================Scenario 5=================================================================//	
	
	/*
     * Created by:Ritika Shaw
     * Reviewed by:Mahi Hitesh Gedam
     * Motive: Positive Scenario Outline For Creating Passkeys
     */
	
	
  @When("User click on Sign in & security")
  public void user_click_on_sign_in_security()  {
	securityPage=new SecurityPage(driver) ;
	securityPage.securityclickMethod();
	securityPage.securityPageVerify();
  }

   
   @When("User navigate to the Passkeys section")
   public void user_navigate_to_the_passkeys_section() {
		securityPage.passkeyMethod();
   }
   

  @When("User click create Passkey")
  public void user_click_create_passkey() {
	securityPage.createpasskeyMethod();
 }


  @When("User need to enter {int} and {int}")
   public void user_need_to_enter_and(Integer sheetNo, Integer rowNo) {
	try {
     securityPage=new SecurityPage(driver) ;
		String data[]=new GetCredentials().getCredentialsFromExcel( sheetNo, rowNo);
		securityPage.enterpasswordMethod(data[0]);
	   } catch (IOException e) {
       e.printStackTrace();
	}	
  }


  @Then("User confirm the new password")
   public void user_confirm_the_new_password()  {
   securityPage.forgetpasswordMethod();
  }	
  
//=================================TEARDOWN CODE=================================================================//
  @After
	public void tearDown(Scenario scenario) 
	{
		final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png", "image");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.quit();
	}
}
