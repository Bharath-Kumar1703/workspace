package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.SigninPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_LoginDDT extends BaseClass
{
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups= {"sanity","regression","master","DDT"})//getting DP in different class
	public void verifyDDT(String email,String pwd,String Exp)
	{
		try
		{
		logger.info("*************DDT Started**************");
		HomePage hp= new HomePage(driver);
		hp.clickMyaccount();
		hp.clickSignin();
		
		SigninPage login= new SigninPage(driver);
		login.siginemail(email);
		login.siginpassword(pwd);
		login.signinbtn();
	
		boolean targetpage=hp.isHomePageExists();
		
		if(Exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				hp.clicklogout();
			}
			else
			{
				Assert.assertTrue(false);
				
			}
		}
		if(Exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(false);
				hp.clicklogout();
			}
			else
			{
				Assert.assertTrue(true);
				
			}
		}
	}
		catch(Exception e)
		{
		
			Assert.fail();
		}
		logger.info("**************DDT ENDED*****************");
	}
}
