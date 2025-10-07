package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.LogoutPage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC12_Logout extends BaseClass {
	
	@Test(groups="sanity")
	public void testLogout()throws InterruptedException{

		try {

			HomePage hp=new HomePage(driver);
	        hp.clickRegister();

	        RegisterPage rp=new RegisterPage(driver);
			rp.clickGender("female");// Selecting gender
			rp.setFirstName("Gopika");// Setting first name
			rp.setLastName("T M");// Setting last name
			rp.setEmail(randomString()+"gmail.com");//setting email
			rp.enterCompany("etherna");
			rp.checkNewsletter();//enable checkbox
			rp.setPassword("gopika@123");
			rp.setConfirmPassword("gopika@123");
			rp.clickRegister();
			
			
			LogoutPage logout=new LogoutPage(driver);
			logout.clickLogout();
			
			
			
			
			LoginPage lp = new LoginPage(driver);
			lp.isLoginButtonDisplayed();
			Assert.assertTrue(lp.isLoginButtonDisplayed(), "Login button is displayed…");

		  } catch (Exception e) {
		    }

}
}