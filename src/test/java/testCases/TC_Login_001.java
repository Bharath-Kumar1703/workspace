package testCases;

import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.SigninPage;
import testBase.BaseClass;

public class TC_Login_001 extends BaseClass 
{
	@Test(groups={"smoke","master"})
	public void login() throws InterruptedException, TimeoutException
	{
		logger.info("******************LoginTest Started******************");
		
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		logger.info("******************Clicked My Acccount******************");
		hp.clickSignin();
		logger.info("******************Signin Clicked******************");
		
		SigninPage login= new SigninPage(driver);
		logger.info("******************Enetered Password******************");
		login.signinbtn();
		logger.info("******************clicke on Sigin Button******************");

		hp.clickMyaccount();
		logger.info("******************clicked on My account******************");
		hp.profile();
		logger.info("******************clicked on My Profile******************");
		hp.username();
		logger.info("******************displayed the User Name******************");

		logger.info("******************LoginTest Ended******************");
	}
}
