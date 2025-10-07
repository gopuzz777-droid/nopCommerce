package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderDetailsPage {
    WebDriver driver;

	public OrderDetailsPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
	
	}
	
	@FindBy(xpath = "//a[normalize-space()='Click here for order details.']")WebElement orderdetails;
	
	@FindBy(xpath = "//a[@class='button-2 print-order-button']")WebElement printorder;
	
	@FindBy(xpath="//h1[normalize-space()='Order information']")WebElement lbl_orderInfo;

	// Click on "Order Details" link
	public void clickOrderDetails() {
	    orderdetails.click();
	}

	// Click on "Print Order" button
	public void clickPrintOrder() {
	    printorder.click();
	}
	public boolean isOrderDetailsDisplayed() {
	    try {
	        return lbl_orderInfo.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	
}
