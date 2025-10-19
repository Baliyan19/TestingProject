package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.RegisterationPage;
import testBase.BaseClass;

public class RegisterationTest extends BaseClass{
		
	@Test(groups={"Regression","Master"})
	public void RegisterTest()
	{	
		logger.info("********************Regression Registartion Starting********************");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickRegisterLink();
		
		RegisterationPage rp=new RegisterationPage(driver);
		rp.EnterFirstName(RandomeStringData());
		rp.EnterLastName(RandomeStringData());
		rp.EnterEmail(RandomeStringData()+"@gmail.com");
		rp.EnterPhone(RandomeNumericData());
		String pwd=RadnomeAplhaNumeric();
		rp.EnterPassword(pwd);
		rp.EnterConfirmPassword(pwd);
		rp.SelectPrivacyPolicy();
		rp.ClickonContinueButton();
		
		Assert.assertEquals(rp.GetConfirmationMessage(),"Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			e.getMessage();
			Assert.fail();
		}
		logger.info("********************Regression Registartion Completed********************");
		
	}

}
