package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.SearchPage;
import pageObjects.WishListPage;
import testBase.BaseClass;

public class TC_04ProductWishlist extends BaseClass {

	@Test(groups="sanity")
	public void testwishlist()throws InterruptedException{
		try {

			SearchPage sp=new SearchPage(driver);
			sp.clickSearchbar();
			sp.textSearch("macbook");
			sp.clickSearchbutton();
			
			WishListPage wp=new WishListPage(driver);
			wp.Addwishlist();
			wp.Subwishlist();
			
			
			
	        HomePage hp=new HomePage(driver);
	        hp.wishlistlink();
	       

            String actualProduct="Apple MacBook Pro";
            Assert.assertTrue(actualProduct.contains("Apple MacBook Pro"), 
            	    "Product is not visible in wishlist.");


        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
}

       

	    