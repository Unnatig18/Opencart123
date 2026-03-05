package testCases;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test
	public void verify_account_registration()
	{
		
		logger.info("**Starting***");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		logger.info("Clicked on Register");
	
		RegistrationPage rp = new RegistrationPage(driver);
		
		logger.info("Providing details");
		rp.setFirstName("ola");
		rp.setLastName("unns");
		rp.setEmail("unnati@gmail.com");
		rp.setTelephone("87655511");
		rp.setPassword("test@123");
		rp.setConfirmPassword("test@123");
		rp.setPrivacyPolicy();
		rp.clickContinue();
		String confmsg = rp.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e) 
		{
			Assert.fail();
		}
		logger.info("Test failed");
	}
	
	


}
