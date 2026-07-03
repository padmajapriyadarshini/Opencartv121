package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//span[normalize-space()='Registation']")
	WebElement lnkRegistation;
	
	@FindBy(linkText="Login")	//login link added to step no.5
	WebElement linkLogin;
	
	public void clickMyAccount()
	{
		lnkMyAccount.click();
	}
	
	public void clickRegister()
	{
		lnkRegistation.click();
	}
	
	public void clickLogin()
	{
		linkLogin.click();
	}
	
}
