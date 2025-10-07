package testCase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.BillingPage;
import pageObjects.HomePage;
import pageObjects.OrderDetailsPage;
import pageObjects.PaymentPage;
import pageObjects.ProductCategoryPage;
import pageObjects.RegisterPage;
import pageObjects.ShippingPage;
import pageObjects.ShoppingCartPage;
import testBase.BaseClass;

public class TC11_TestOrderDetails extends BaseClass {
	Logger logger = LogManager.getLogger(this.getClass());

	
	
	@Test(groups="regression")
	public void testOrderdetails()throws InterruptedException{
		try {
	        logger.info("***** Starting testOrderdetails *****");

			HomePage hp=new HomePage(driver);
	        hp.clickRegister();
	        logger.info("HomePage object created");

	       RegisterPage rp=new RegisterPage(driver);
	        logger.info("Clicked on Register link");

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
	        logger.info("ProductCategoryPage object created");

			pp.selectCategory();
			pp.clickAddtocart();
			
			
			ShoppingCartPage cp=new ShoppingCartPage(driver);
	        logger.info("ShoppingCartPage object created");

			cp.Shoppingcart();
			cp.enableCheckbox();
			cp.button();
			
			
			BillingPage bp=new BillingPage(driver);
	        logger.info("BillingPage object created");

			bp.fillBillingAddress("India", "Goa", "Agoda", "ABC Villa second street", "5675", "1234567890");
			bp.clickBillingContinue();
			
			
			ShippingPage sp=new ShippingPage(driver);
	        logger.info("ShippingPage object created");

			sp.chooseShippingOption();
			
			
			PaymentPage pay=new PaymentPage(driver);
	        logger.info("PaymentPage object created");

			pay.choosePaymentMethod();
			pay.continuePaymentMethod();
			pay.continuePaymentInfo();
			pay.confirmOrder();
			
			OrderDetailsPage op=new OrderDetailsPage(driver);
	        logger.info("OrderDetailsPage object created");

			op.clickOrderDetails();
			op.clickPrintOrder();
			
			 //Assertion: verify Order Details page is displayed
			 boolean orderDetailsVisible = op.isOrderDetailsDisplayed();
			 Assert.assertTrue(orderDetailsVisible, "Order Details page was not displayed after confirming order");

			 logger.info("***** Finished testOrderdetails *****");

	}catch (Exception e) {
        logger.error("Test failed due to exception: " + e.getMessage());

	}
	}
}
