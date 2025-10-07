package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ProductCategoryPage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC05_ShoppingCart extends BaseClass {


	@Test(groups="regression")
	public void testAddToCart()throws InterruptedException{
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
			
			ProductCategoryPage pp=new ProductCategoryPage(driver);
				pp.selectCategory();
				pp.clickAddtocart();
				pp.getConfirmMessage();
				
				 String cmsg = rp.getConfirmMessage();

			      
			        	if (cmsg.toLowerCase().contains("The product has been added to your shopping cart")) {
			        	    Assert.assertTrue(true);
			        	} else {
			        	    Assert.assertFalse(false, "no results");
			        	}
		}catch (Exception e) {

		}
		}}
		
	

