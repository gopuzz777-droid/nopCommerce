package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
    WebDriver driver ;

	public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
	}
      //Locating elements using xpath
    	
    	@FindBy(xpath="//span[@class='cart-label']")WebElement shoppingcart;
 
    	@FindBy(xpath="//select[@id='checkout_attribute_1']")WebElement giftwrapping;

    	@FindBy(xpath="//input[@id='termsofservice']")WebElement checkbox;
    	
    	@FindBy(xpath="//button[@id='checkout']")WebElement checkoutbtn;
    	
    		    	   

    	
    	    
    	 public void Shoppingcart() {
    		 shoppingcart.click();
    	 
    	    }
		 
		 public void Wrapping() {
				giftwrapping.click();
			 }
		 
		 public void enableCheckbox() {
				checkbox.click();
			 }

		 public void button() {
				checkoutbtn.click();
		 
		    }

}

