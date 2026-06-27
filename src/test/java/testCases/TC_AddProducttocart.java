package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Img52;
import pageObjects.MensCollection;
import pageObjects.SigninPage;
import testBase.BaseClass;

public class TC_AddProducttocart extends BaseClass 
{
	@Test
	public void Addtocart() throws InterruptedException
	{

		logger.info("******************LoginTest Started******************");
		
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		hp.clickSignin();
		SigninPage login= new SigninPage(driver);
		login.signinbtn();
		logger.info("******************Log in Sucessfull ******************");
		
		hp.clickmens();
		
		MensCollection men= new MensCollection(driver);
		logger.info("******************clicked on Men Collection ******************");
		Thread.sleep(10000);
		men.clickimg52();
		logger.info("******************clicked on Img52 ******************");
		
		Img52 img52= new Img52(driver);
		img52.selectcolor();
		logger.info("******************clicked on color ******************");
		img52.selectsize();
		logger.info("******************clicked on size ******************");
		img52.clickquanityplus();
		logger.info("******************clicked on Men Quantity ******************");
		img52.addtowishlist();
		logger.info("******************Added to wishlist******************");
		img52.cart();
		logger.info("******************clicked on Added to cart ******************");

	}
}
