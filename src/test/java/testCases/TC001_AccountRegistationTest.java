package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistationTest extends BaseClass {
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registation()
	{	
		logger.info("***** Starting TC001_AccountRegistationTest *****");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on my account link");
				
		hp.clickRegister();
		logger.info("Clicked on registation link");
		
		AccountRegistationPage reg=new AccountRegistationPage(driver);
		
		logger.info("Providing customer details");
		reg.setFirstName(randomeString().toUpperCase());
		reg.setLastName(randomeString().toUpperCase());
		reg.setEmail(randomeString()+"@gmail.com");
		reg.setTelephone(randomeNumber());
		
		
		String password=randomAlphanumberic();
		
		reg.setPassword(password);
		reg.setConfrimPassword(password);
		
		reg.setPrivecyPolicy();
		reg.setContinue();
		
		logger.info("validating expected msg");
		String conmsg=reg.getConfimationMsg();
		if(conmsg.equals("Your Account has been created"))
		{
			Assert.assertTrue(true);
		}
		else 
		{
			logger.error("test failed");
			logger.debug("debug logs");
	        Assert.assertTrue(false);
		}
		
		//Assert.assertEquals(conmsg, "Your Account has been created");
		}
		catch(Exception e)
		{
			//logger.error("test failed");
			//logger.debug("debug logs");
			Assert.fail();
		}
		logger.info("***** Finished TC001_AccountRegistationTest *****");
	}
}	
