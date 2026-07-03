package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistationPage extends BasePage
{
	WebDriver driver;
	
	public AccountRegistationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txttelephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confrim']")
	WebElement txtconfrimpassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkpolicy;
	
	@FindBy(xpath="//input[@value='continue']")
	WebElement btncontinue;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account has been created']")
	WebElement msgconfirmation;
	
	
	
	public void setFirstName(String fname)
	{
		txtfirstname.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		txtlastname.sendKeys(lname);
	}
	
	
	public void setEmail(String email)
	{
		txtemail.sendKeys(email);
	}
	
	
	public void setTelephone(String tel)
	{
		txttelephone.sendKeys(tel);
	}
	
	
	public void setPassword(String pwd)
	{
		txtpassword.sendKeys(pwd);
	}
	
	
	public void setConfrimPassword(String pwd)
	{
		txtconfrimpassword.sendKeys(pwd);
	}
	
	
	public void setPrivecyPolicy()
	{
		chkpolicy.click();
	}
	
	public void setContinue()
	{
		//slo1
		btncontinue.click();
		
		//sol2
		//btncontinue.submit();
		
		//sol3
		//Action act=new Action(driver);
		//act.moveToElement(btncontinue).click().perform()	
		
		//sol4
		//JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("argument[0].click();",btncontinue);
		
		//sol5
		//btncontinue.sendKeys(Keys.RETURN);
		
		//sol6
		//WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		//mywait.until(ExpectedConditions.elementToBeClickable(btncontinue)).click();
	}
	
	
	public String getConfimationMsg() {
		try {
			return(msgconfirmation.getText());
		}catch(Exception e) {
			return(e.getMessage());
		}
	}
}
