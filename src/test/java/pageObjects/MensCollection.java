package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MensCollection extends BasePage
{
	public MensCollection(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//body/div/main/div/div/div/div/div/div[1]/div[2]/p[1]")WebElement img52;
	@FindBy(xpath="//img[@id='image-54']")WebElement img54;
	@FindBy(xpath="//img[@id='image-56']")WebElement img56;
	@FindBy(xpath="//img[@id='image-58']")WebElement img58;
	@FindBy(xpath="//img[@id='image-60']")WebElement img60;
	@FindBy(xpath="//img[@id='image-62']")WebElement img62;
	@FindBy(xpath="//img[@id='image-64']")WebElement img64;
	@FindBy(xpath="//img[@id='image-66']")WebElement img66;
	
	public void clickimg52()
	{
		img52.click();
	}
	
	public void clickimg54()
	{
		img54.click();
	}
	
	public void clickimg56()
	{
		img56.click();
	}
	
	public void clickimg58()
	{
		img58.click();
	}
	
	public void clickimg60()
	{
		img60.click();
	}
	public void clickimg62()
	{
		img62.click();
	}
	
	public void clickimg64()
	{
		img64.click();
	}
	
	public void clickimg66()
	{
		img66.click();
	}
	
}
