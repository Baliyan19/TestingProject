package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterationPage extends BasePage{
		
	public RegisterationPage(WebDriver driver)
	
	{
		super(driver);
	}
	
	//Locators
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement FirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement LastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement Email;
	
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement Phone;
	
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement Password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement Confpassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement PrivacyPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement ContinueButton;
	
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement ConfirmationMessage;
	
	//Action Methods
	
	public void EnterFirstName(String firstname)
	{
		FirstName.sendKeys(firstname);
	}
	
	public void EnterLastName(String lastname)
	{
		LastName.sendKeys(lastname);
	}
	public void EnterEmail(String email)
	{
		Email.sendKeys(email);
	}
	public void EnterPhone(String phone)
	{	
		Phone.sendKeys(phone);
	}
	public void EnterPassword(String pwd)
	{
		Password.sendKeys(pwd);
	}
	public void EnterConfirmPassword(String pwd)
	{
		Confpassword.sendKeys(pwd);
	}
	public void SelectPrivacyPolicy()
	{
		PrivacyPolicy.click();
	}
	public void ClickonContinueButton()
	{
		ContinueButton.click();
	}
	
	public String GetConfirmationMessage()
	{
		try
		{
			return ConfirmationMessage.getText();
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
