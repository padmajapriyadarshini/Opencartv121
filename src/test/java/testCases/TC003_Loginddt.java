package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_Loginddt extends BaseClass
{
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="datadriven")
	public void verify_loginddt(String mail, String pwd, String exp) throws InterruptedException
	{	
		
		logger.info("***** Starting TC002_LoginTest *****");

		try
		{
		//HomePage			
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		//Login page
		LoginPage ip=new LoginPage(driver);
		ip.setEmail(mail);
		ip.setPassword(pwd);
		ip.clickLogin();
		
		//MyAccount
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExists();
		
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				macc.clickLogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
			
		
		if(exp.equalsIgnoreCase("invalid"))
		{
			if(targetpage==true)
			{
				macc.clickLogout();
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
		Thread.sleep(5000);
		
		logger.info("***** finish TC002_LoginTest *****");

	}
}
