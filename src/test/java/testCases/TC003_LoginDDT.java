package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
/*Data is valid  - login success - test pass  - logout
		           login failed - test fail

Data is invalid - login success - test fail  - logout
		          login failed - test pass
*/
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)  //importing dataprovider created in diff class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("********Starting TC003********");
		try 
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		MyAccountPage ap=new MyAccountPage(driver);
		boolean targetpage= ap.isMyAccountPageExists();
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{
				ap.clickLogout();
				Assert.assertTrue(true);
				
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invaid"))
		{
			if(targetpage==true)
			{
				ap.clickLogout();
				Assert.assertTrue(false);
				
			}
			else
			{
				Assert.assertTrue(true);
			}
	    }
		}catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("*******Finished TC003******");

	
	}
}
