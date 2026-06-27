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

	@FindBy(xpath="//span[@aria-label='Profile']")WebElement Myaccount;
	@FindBy(xpath="//a[contains(text(),'Sign In')]")WebElement signin;
	@FindBy(xpath="//a[contains(text(),'Sign Up')]")WebElement signUp;
	@FindBy(xpath="//span[normalize-space()='Wish List']")WebElement wishlist;
	@FindBy(xpath="//span[contains(text(),'Shopping Cart']")WebElement cart;
	@FindBy(xpath="//span[normalize-space()='Checkout']")WebElement checkout;
	@FindBy(xpath="//span[@aria-label='Profile']")WebElement profile;
	@FindBy(xpath="//button[normalize-space()='Logout']")WebElement logout;
	@FindBy(xpath="//p[@class='font-dmserif text-xl']")WebElement userName;
	@FindBy(xpath="//a[normalize-space()='Orders']")WebElement orders;
	@FindBy(xpath="//p[normalize-space()='Mens']")WebElement mens;
	

	//p[@class='font-dmserif text-xl']
	//a[normalize-space()='Orders']
	public void clickMyaccount()
	{
		Myaccount.click();
	}
	public void clickSignin()
	{
		signin.click();
	}
	public void clicksignup()
	{
		signUp.click();
	}
	public void clickMywishlist()
	{
		wishlist.click();
	}
	public void clickcart()
	{
		cart.click();
	}
	public void clickcheckout()
	{
		checkout.click();
	}
	public void profile()
	{
	    profile.click();
	}
	public void clicklogout()
	{
		logout.click();
	}
	public boolean isHomePageExists()
	{
	    return Myaccount.isDisplayed();
	}
	public String username()
	{
		String user=userName.getText();
		if(user.equals("test"));
		return user;
	}
	public void clickwishlist()
	{
		wishlist.click();
	}
	public void clickorers()
	{
		orders.click();
	}
	public void clickmens()
	{
		mens.click();
	}


}