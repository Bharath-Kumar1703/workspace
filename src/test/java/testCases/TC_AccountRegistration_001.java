package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.SignUpPage;
import testBase.BaseClass;

public class TC_AccountRegistration_001 extends BaseClass 
{
	@Test(groups={"smoke","regression","master"})
	public void  Accountregister()
	{
		logger.info("************Strting Test case*******************");
		try {
		HomePage home= new HomePage(driver);
		logger.info("************Home Page*******************");
		home.clickMyaccount();
		logger.info("************Clicked on My account*******************");
		home.clicksignup();
		logger.info("************Signup Clicked*******************");
		

		logger.info("************providing details in signup*******************");
		SignUpPage register = new SignUpPage(driver);
		register.setFirstName(randomstringfname().toUpperCase());
		register.setLastName(randomstringlname());
		register.setemail(randomstring()+"@gmail.com");
		String pwd=register.setpassword(randomstringpwd());
		register.setconfirmpassword(pwd);
		register.chksubscribe();
		Thread.sleep(1000);
		register.Registerbutton();
		System.out.println(driver.getWindowHandle());
		}
		catch(Exception e)
		{
			logger.error("Test Failed due to exception: ", e);
            Assert.fail("Test case failed due to exception: " + e.getMessage());
		}
		logger.info("************Test case executed*******************");
	}
}