package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Img52 extends BasePage 
{
	public Img52(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//select[@id='attribute_23']")WebElement coloroption;
	@FindBy(xpath="//select[@id='attribute_24']")WebElement sizeoption;
	@FindBy(xpath="//span[@aria-label='Increase Quantity']")WebElement quantityplus;
	@FindBy(xpath="//span[@aria-label='Decrease Quantity']")WebElement quanityminus;
	@FindBy(xpath="//p[@class='w-2.5 select-none text-center max-sm:text-sm']")WebElement quantityno;
	@FindBy(xpath="//div[@aria-label='Add To Wishlist']")WebElement wishlist;
	@FindBy(xpath="//button[normalize-space()='Add To Cart']")WebElement addtocart;
	
	public void selectcolor()
	{
		driver.switchTo().frame(1);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement drp = wait.until(ExpectedConditions.visibilityOfElementLocated((By) coloroption));
		((Select) drp).selectByContainsVisibleText("Blue");
	}
	public void selectsize()
	{
		Select drp= new Select(sizeoption);
		drp.selectByValue("M");
	}
	public void clickquanityplus()
	{
		quantityplus.click();
	}
	public void clickquanityminus()
	{
		quantityplus.click();
	}
	public void addtowishlist()
	{
		wishlist.click();
	}
	public void cart()
	{
		addtocart.click();
	}
	
}
