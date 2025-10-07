package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FilterPage {
    WebDriver driver;

public FilterPage(WebDriver driver) {        
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}
	//Locating elements using xpath
	    @FindBy(xpath = "//ul[@class='top-menu notmobile']//a[normalize-space()='Apparel']")WebElement apparel;
	    
	    @FindBy(xpath = "//a[@title='Show products in category Shoes'][normalize-space()='Shoes']")WebElement shoes;

	 
	
	    // Color Filter Elements
	   @FindBy(xpath = "//input[@id='attribute-option-14']")WebElement greyColorCheckbox;
	
	    // Manufacturer Filter Elements
	    @FindBy(xpath = "//label[contains(text(), 'Nike')]")WebElement nikeManufacturerCheckbox;
	    
	    // Methods for interactions
	    
	    public void categoryApparel() {
	    	apparel.click();
	    }

	    public void subcategoryShoes() {
	    	shoes.click();
	    	// Methods for interacting with elements
	       
	   
	        }
	        
	        public void selectColor(String color) {
	         greyColorCheckbox.click();
	                    }
	    
	        public void selectManufacturer(String manufacturer) {
	                    nikeManufacturerCheckbox.click();
	                }
}

