package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test
	public void verify_login()
	{
		logger.info("*****Starting LoginTest*******");
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		logger.info("Logged In Successfully");
		
		MyAccountPage ap = new MyAccountPage(driver);
		boolean targetPage= ap.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage);
		logger.info("MyAccount Page is displayed");
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*****Finished******");
		
	}

}
