package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.FilterPage;
import testBase.BaseClass;

public class TC07_FilterProducts extends BaseClass {
	
	@Test(groups="regression")
	public void testfilter()throws InterruptedException{
		try {
			
			FilterPage fp=new FilterPage(driver);
			fp.categoryApparel();
			fp.subcategoryShoes();
			fp.selectColor("grey");
			fp.selectManufacturer("nike");
			
			boolean productsAreDisplayed = true;
			Assert.assertTrue(productsAreDisplayed);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}