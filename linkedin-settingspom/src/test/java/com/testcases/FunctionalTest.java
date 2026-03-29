package com.testcases;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.pages.DisplayModePage;
import com.pages.HomePage;
import com.pages.JobNotificationPage;
import com.pages.ProfileInfoPage;
import com.pages.SecurityPage;
import com.pages.SettingsPage;

public class FunctionalTest extends BaseTest {

	HomePage homePage;
	DisplayModePage displayModePage;
	JobNotificationPage jobnotificationPage;
	SettingsPage settingsPage;
	ProfileInfoPage profileinfoPage;
	SecurityPage securityPage;

//TestCase 1
	
	@Test(dataProvider = "dp1")
	public void SignInPageTestMethod(String uName, String pswd) {
		signIn = initT("chrome");
		signIn.setUname(uName);
		signIn.setPwd(pswd);
		signIn.clickSubmitBtn();
	}

	@DataProvider(name = "dp1")
	public Object[][] searchTextDataProvider() {
		Object[][] data = new Object[1][2];
		data[0][0] = "ritikashaw190@gmail.com";
		data[0][1] = "Dibirinenari@67";
		return data;
	}

//TestCase 2

	@Test(dataProvider = "dp1")
	public void HomePageTestMethod(String uName, String pswd) {
		signIn = initT("chrome");
		signIn.setUname(uName);
		signIn.setPwd(pswd);
		homePage = signIn.clickSubmitBtn();
		homePage.homepageVerify();
		homePage.notifiMethod();
		homePage.settingsMethod();
	}

//TestCase 3

	@Test(dataProvider = "dp1")
	public void SettingsPageTestMethod(String uName, String pswd) {
		signIn = initT("chrome");
		signIn.setUname(uName);
		signIn.setPwd(pswd);
		homePage = signIn.clickSubmitBtn();
		homePage.notifiMethod();
		settingsPage = homePage.settingsMethod();
		settingsPage.settingsPageVerify();
	}

//TestCase 4

	@Test(dataProvider = "dp1")
	public void JobPageTestMethod(String uName, String pswd) {
		signIn = initT("chrome");
		signIn.setUname(uName);
		signIn.setPwd(pswd);
		homePage = signIn.clickSubmitBtn();
		homePage.notifiMethod();
		settingsPage = homePage.settingsMethod();
		settingsPage.settingsPageVerify();
		jobnotificationPage = settingsPage.jobNotificationPageBtn();
		jobnotificationPage.jobNotificationMethod();
		jobnotificationPage.onNotificationButton();
	}

//TestCase 5
	@Test(dataProvider = "dp1")
	public void DisplayPageTestMethod(String uName, String pswd) {
		signIn = initT("chrome");
		signIn.setUname(uName);
		signIn.setPwd(pswd);
		homePage = signIn.clickSubmitBtn();
		homePage.notifiMethod();
		settingsPage = homePage.settingsMethod();
		settingsPage.settingsPageVerify();
		jobnotificationPage = settingsPage.jobNotificationPageBtn();
		displayModePage = jobnotificationPage.displayModePageBtn();
		displayModePage.acccountPreferenceMethods();
		displayModePage.displayMethod();
		displayModePage.clickRadioButton();
	}


}