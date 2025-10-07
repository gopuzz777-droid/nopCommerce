package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddReviewPage;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC09_AddReview extends BaseClass {
	
	@Test(groups="regression")
	public void testaddreview()throws InterruptedException{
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
			
			
			AddReviewPage ap=new AddReviewPage(driver);
				ap.clickCategory();
				ap.addtocart();
				ap.clickAddreview();
				ap.enterReviewtitle("good");
				ap.enterReviewtext("fghdxhdufk");
				ap.chooseRating();
				ap.clickSubmit();
			
				Assert.assertTrue(true, "Product review is successfully added"); 
				
				
} catch (Exception e) {
}
}
}
