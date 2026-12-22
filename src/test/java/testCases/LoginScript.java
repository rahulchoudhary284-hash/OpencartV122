package testCases;

import org.testng.Assert;

import org.testng.annotations.Test;


import pageObjects.LoginPage;
import testBase.BaseClass;

public class LoginScript extends BaseClass {

	@Test
	public void verifyLogin() throws InterruptedException {
		LoginPage LoginPageObj = new LoginPage(driver);

		LoginPageObj.Login(p.getProperty("username"),p.getProperty("password"));
		
		 
		Thread.sleep(3000);
		
		Assert.assertEquals(driver.getCurrentUrl(),
				"file:///C:/Selenium/OfflineWebsiteForSelenium/OfflineWebsite/pages/examples/dashboard.html");
		 
	}

}