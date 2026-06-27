package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SigninPage extends BasePage
{
	public SigninPage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath="//input[@name='email']")WebElement Email;
	@FindBy(xpath="//input[@id='password']")WebElement Password;
	@FindBy(xpath="//label[@class='icon-uncheck peer-checked:icon-check-box cursor-pointer text-2xl text-navyBlue peer-checked:text-navyBlue max-sm:text-xl']")WebElement showPassword;
	@FindBy(xpath="//button[@type='submit']")WebElement submitbtn;
	
	public void siginemail(String email)
	{
		Email.clear();
		Email.sendKeys(email);
	}
	public void siginpassword(String Pwd)
	{
		Password.clear();
		Password.sendKeys(Pwd);
	}
	public void chkshowpwd()
	{
		showPassword.click();
	}
	public void signinbtn()
	{
		submitbtn.click();
	}
	
	
}
