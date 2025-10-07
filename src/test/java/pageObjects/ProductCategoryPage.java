package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCategoryPage {
    WebDriver driver;


	public ProductCategoryPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
}
	
//Locating elements using xpath
	
	@FindBy(xpath="//a[normalize-space()='Jewelry']")WebElement jewelry;
	
	@FindBy(xpath="//div[@class='products-wrapper']//div[2]//div[1]//div[2]//div[3]//div[2]//button[1]")WebElement Addtocart;
	
	@FindBy(xpath="//a[normalize-space()='shopping cart']")WebElement confirmmessage;

	@FindBy(xpath="//span[@class='cart-label']")WebElement shoppingcart;
	
	@FindBy(xpath="//input[@id='termsofservice']")WebElement checkbox;
	
	@FindBy(xpath="//button[@id='checkout']")WebElement checkout;

	
	public void selectCategory(){
		jewelry.click();
		}
	public void clickAddtocart(){
		Addtocart.click();
	
	}
	public String isDisplayed() {
		return("confirmmessage.getText()");
	}
	public void getConfirmMessage() {
		confirmmessage.isDisplayed();
	}
	public void clickShoppingcart(){
		shoppingcart.click();
}
	public void clickCheckbox(){
		checkbox.click();
}
	public void clickCheckout(){
		checkout.click();
	}

}
	
