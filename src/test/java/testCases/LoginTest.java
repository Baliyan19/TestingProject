package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginTest extends BaseClass{
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups={"Sanity","Master"})
	public void LoginTesti(String email, String pass, String exp)
	{
		logger.info("********************Sanity Login Started********************");
		
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLoginLink();
		
		LoginPage lp=new LoginPage(driver);
		lp.EnterEmail(email);
		lp.EnterPassword(pass);
		lp.CLickLoginButton();
				
		MyAccountPage my=new MyAccountPage(driver);
		Boolean status= my.isMyAccountPageExist();
		
		if (exp.equalsIgnoreCase("Valid"))
		{
			if (status==true)
			{
				
				my.ClickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
				
			}
		}
		
		if (exp.equalsIgnoreCase("Invalid"))
		{
			if (status==true)
				{
				my.ClickLogout();
				Assert.assertTrue(false);
				}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		
		
		
		logger.info("********************Sanity Login Completed********************");
	}
}
