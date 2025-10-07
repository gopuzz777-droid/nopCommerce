package testCase;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import pageObjects.BillingPage;
import pageObjects.HomePage;
import pageObjects.PaymentPage;
import pageObjects.ProductCategoryPage;
import pageObjects.RegisterPage;
import pageObjects.ShippingPage;
import pageObjects.ShoppingCartPage;
import testBase.BaseClass;

public class TC06_CartCheckout extends BaseClass {


		@Test(groups="sanity")
		public void testcheckout()throws InterruptedException{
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
				
				
				ShoppingCartPage cp=new ShoppingCartPage(driver);
				cp.Shoppingcart();
				cp.enableCheckbox();
				cp.button();
				
				
				BillingPage bp=new BillingPage(driver);
				bp.fillBillingAddress("India", "Goa", "Agoda", "ABC Villa second street", "5675", "1234567890");
				bp.clickBillingContinue();
				
				
				ShippingPage sp=new ShippingPage(driver);
				sp.chooseShippingOption();
				
				
				PaymentPage pay=new PaymentPage(driver);
				pay.choosePaymentMethod();
				pay.continuePaymentMethod();
				pay.continuePaymentInfo();
				pay.confirmOrder();
				
				 
				String expected = "Your order has been successfully processed!";
				String actual = driver.findElement(By.id("orderSuccessMessage")).getText();
				assertEquals(expected, actual);

			    
				assertEquals("Success message should appear after placing an order",
			             "Your order has been successfully processed!",actual);

		    } catch (Exception e) {

		}
		}
}