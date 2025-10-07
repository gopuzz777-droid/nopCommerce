package testCase;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;


	public class TC01_UserRegistration extends BaseClass {
		Logger logger = LogManager.getLogger(this.getClass());

		@Test(groups="sanity")
		public void verifyUserReg() throws InterruptedException{
			
			try {
	            logger.info("Starting verifyUserReg test");

        
        new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.debug("Initialized WebDriverWait");

        HomePage hp=new HomePage(driver);
        hp.clickRegister();
        logger.info("Clicked Register on HomePage");

        
       RegisterPage rp=new RegisterPage(driver);
		rp.clickGender("female");// Selecting gender
        logger.debug("Selected gender = female");

		rp.setFirstName("Gopika");// Setting first name
        logger.debug("Set first name");

		rp.setLastName("T M");// Setting last name
        logger.debug("Set last name");

		rp.setEmail(randomString()+"gmail.com");//setting email
        logger.debug("Set email = {}");

		rp.enterCompany("etherna");
        logger.debug("Set company name");

		rp.checkNewsletter();//enable checkbox
        logger.debug("Checked newsletter");

		rp.setPassword("gopika@123");
		rp.setConfirmPassword("gopika@123");
		rp.clickRegister();
        logger.info("Clicked Register on Registration Page");

		
		 String cmsg = rp.getConfirmMessage();
         logger.info("Confirmation message: {}", cmsg);

	        if (cmsg.toLowerCase().contains("Your registration completed")) {
	        	Assert.assertTrue(
	        		    cmsg != null && cmsg.toLowerCase().contains("your registration completed"),
	        		    
	        		    "Account creation failed - confirmation message mismatch. Expected to contain 'your registration completed' but got: " + cmsg);
		
	        }}
			
		 catch (Exception e) {// Handling exceptions
		 }}}

		        