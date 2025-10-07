package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WishListPage {
    WebDriver driver;

public WishListPage(WebDriver driver) {
        this.driver = driver;
 PageFactory.initElements(driver, this);

	}
      //Locating elements using xpath
    	
    	@FindBy(xpath="//button[@title='Add to wishlist']")WebElement addwishlist;

    	@FindBy(xpath="//button[@id='add-to-wishlist-button-4']")WebElement subwishlist;

	
    	
    	 public void Addwishlist() {
    		 addwishlist.click();
    	 }
    	 
    	 public void Subwishlist() {
    		 subwishlist.click();
    	 }

		 public Object WishlistProduct() {
			return null;
		 }
}


