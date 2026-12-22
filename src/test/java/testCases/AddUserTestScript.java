package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;


import pageObjects.AddUserPage;
import pageObjects.DashboardPage;
import pageObjects.LoginPage;
import pageObjects.UserPage;




public class AddUserTestScript extends testBase.BaseClass{

	@Test
	public void verifyAddUser() throws InterruptedException {

		LoginPage LoginPageObj = new LoginPage(driver);

		LoginPageObj.Login(p.getProperty("username"),p.getProperty("password"));
		
		
		Thread.sleep(3000);
		
		Assert.assertEquals(driver.getCurrentUrl(),
				"file:///C:/SSSelenium/OfflineWebsiteForSelenium/OfflineWebsite/pages/examples/dashboard.html");
		
	
		
		DashboardPage DashboardPageObj = new DashboardPage(driver);

		DashboardPageObj.clickOnUserTab();
		
		
		UserPage UsersPageObj = new UserPage(driver);

		UsersPageObj.clickOnAddUserButton();
		

		AddUserPage AddUserPageObj = new AddUserPage(driver);

		AddUserPageObj.fillForm("Prashant", "99887776655", "prashnat@gmail.com", "1234","HP");
		

		Thread.sleep(3000);
	}
}