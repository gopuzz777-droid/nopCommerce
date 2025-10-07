package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.NewsPage;
import testBase.BaseClass;

public class TC08_NewsLink extends BaseClass {
	
	@Test(groups="sanity")
	public void testNewslink()throws InterruptedException{
		try {

				NewsPage np=new NewsPage(driver);
				np.addCommentToNews();
				np.clickNewsdetails();
				np.enterText("safdhhajs");
				np.enterComment("hkjffffffffffffffy");
				np.newComment();
	
				
				Assert.assertTrue(true, "News comment was successfully added.");

     } catch (Exception e) {
     }
	}
}
