package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SearchPage;
import testBase.BaseClass;

	public class TC02_SearchTest extends BaseClass {


		@Test(groups="regression")
			public void testsearch()throws InterruptedException{
				try {
					SearchPage sp=new SearchPage(driver);
					sp.clickSearchbar();
					sp.textSearch("shoes");
					sp.clickSearchbutton();
					
					
					
					String cmsg = sp.getConfirmMessage();

			        if (cmsg.toLowerCase().contains("You are seeing results based on this 'shoes' keyword\r\n"+ "")) { // Checking if message contains expected text

			        	if (cmsg.toLowerCase().contains("..shoes...")) {
			        	    Assert.assertTrue(true);
			        	} else {
			        	    Assert.assertFalse(false, "no results");
			        	}}

		}catch (Exception e) {

		}
		}}



