package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShippingPage {
	 WebDriver driver; 

	public ShippingPage(WebDriver driver) {
        this.driver = driver;
  PageFactory.initElements(driver, this);
}


//Shipping method

@FindBy(xpath ="//button[@class='button-1 shipping-method-next-step-button']")
WebElement shippingOption;



public void chooseShippingOption() {
    shippingOption.click();
}
}