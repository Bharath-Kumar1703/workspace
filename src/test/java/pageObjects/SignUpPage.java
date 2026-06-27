package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignUpPage extends BasePage
{
	public SignUpPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h1[contains(text(),'Your Account Has Been Created!')]")WebElement confirmation;
	@FindBy(xpath="//input[@placeholder='First Name']")WebElement txtfirstName;
	@FindBy(xpath="//input[@placeholder='Last Name']")WebElement txtlastName;
	@FindBy(xpath="//input[@placeholder='email@example.com']")WebElement txtemail;
	@FindBy(xpath="//input[@placeholder='Password']")WebElement txtpassword;
	@FindBy(xpath="//input[@placeholder='Confirm Password']")WebElement txtconfirmpassword;
	@FindBy(xpath="//label[contains(text(),'Subscribe to newsletter')]")WebElement subscribe;
	@FindBy(xpath="//label[@id='agreement']")WebElement Aggrement;
	@FindBy(xpath="//button[contains(text(),'Register')]")WebElement Registerbtn;
	
	public String setFirstName(String fname )
	{
		txtfirstName.sendKeys(fname);
		return fname;
	}
	
	public void setLastName(String lname )
	{
		txtlastName.sendKeys(lname);
	}
	
	public String setemail(String email )
	{
		txtemail.sendKeys(email);
		return email;
	}
	
	public String setpassword(String pwd )
	{
		txtpassword.sendKeys(pwd);
		return pwd;
	}
	
	public void setconfirmpassword(String confirmpwd )
	{
		txtconfirmpassword.sendKeys(confirmpwd);
	}
	public void chksubscribe()
	{
		subscribe.click();
	}
	public void chkAgrement()
	{
		Aggrement.click();
	}
	
	public void Registerbutton()
	{
		Registerbtn.click();
	}
	public String getconfirmation()
	{
		try
		{
			return(confirmation.getText());
		}catch(Exception e)
		{
			return(e.getMessage());
		}
	}
	
	
	
	
	

}
