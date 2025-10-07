package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC03_CurrencyDropdown extends BaseClass {
	
	@Test(groups="regression")
	public void testcurrencyDropdown()throws InterruptedException{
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
			
				        
		        hp.selectCurrency("Euro");
		Thread.sleep(3000);
			
		SearchPage sp=new SearchPage(driver);
		sp.clickSearchbar();
		sp.textSearch("shoes");
		sp.clickSearchbutton();
		
		Thread.sleep(3000);

        // verify a product price shows the Euro symbol
  
		Assert.assertTrue(sp.priceText().contains("€"), "Euro symbol missing");



        }
		
	 catch (Exception e) {// Handling exceptions
	 }}}
			
			
			

	
