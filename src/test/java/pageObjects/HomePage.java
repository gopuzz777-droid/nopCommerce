package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    WebDriver driver;

	public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
	 }
	
	//locate xpath
	
	 @FindBy(xpath="//a[@class='ico-register']")
	 WebElement lnk_register;	
	 
	 @FindBy(xpath="//a[@class='ico-login']")
	 WebElement lnk_login;
	 

	 
	 @FindBy(xpath="//a[@class='ico-login']")
	 WebElement lnk_loginVisible;
	 
	 
	 @FindBy(xpath="//span[@class='wishlist-label']")
	 WebElement lnk_wishlist;	 
	 
	 @FindBy(xpath="//select[@id='customerCurrency']")
	 WebElement currencydropdown;
	 
	 @FindBy(xpath="//span[@class='cart-label']")
	 WebElement ShoppingCart;



//method call
public void clickRegister() {
	lnk_register.click();
}
public void clickLogin() {
	lnk_login.click();

}
public boolean loginLink() {
	return lnk_loginVisible.isDisplayed();
}


public void wishlistlink() {
	lnk_wishlist.click();
}
public void selectCurrency(String currency) {
    Select select = new Select(currencydropdown);
    select.selectByVisibleText(currency);

}
}


