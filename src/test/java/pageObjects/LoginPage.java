package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
		@FindBy(xpath = "//input[@id='input-email']")
		WebElement txtEmailAddress;
		
		WebElement txtPassword = driver.findElement(By.xpath("//input[@id='input-password']"));
		
		@FindBy(xpath = "//input[@class='btn btn-primary']")
		WebElement btnLogin;
		
		public void setEmail(String email)
		{
			txtEmailAddress.sendKeys(email);
		}
		
		public void setPassword(String pwd)
		{
			txtPassword.sendKeys(pwd);
		}
		
		public void clickLogin()
		{
			btnLogin.click();
		}
		
		
		
		
	

}
