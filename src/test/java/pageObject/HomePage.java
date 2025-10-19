package pageObject;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement MyAccountLink;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement RegisterLink;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
	WebElement LoginLink;
	
	//Action Methods
	public void ClickMyAccount()
	{
		
		MyAccountLink.click();
	}
	
	public void ClickRegisterLink()
	{
		RegisterLink.click();
	}
	
	public void ClickLoginLink()
	{
		LoginLink.click();
	}

}
