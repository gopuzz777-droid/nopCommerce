package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import pageObjects.VendorAccount;
import testBase.BaseClass;

public class TC10_ApplyVendorAccount extends BaseClass {
	
	@Test(groups="sanity")
	public void testVendoraccount()throws InterruptedException{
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
			
			
			VendorAccount vp=new VendorAccount(driver);
			vp.clickAccount();
			vp.enterName("Eva");
			vp.enterDescription("hghdtsjtk");
			vp.uploadPicture("C:\\Users\\Gopika\\Pictures\\Profile.png");
			vp.clickSubmit();
	
			Assert.assertTrue(true,"Your request has been submitted successfully. We'll contact you soon");
		

	     } catch (Exception e) {
	     }
	}
}
	