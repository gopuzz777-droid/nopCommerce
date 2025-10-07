package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BillingPage {
    WebDriver driver;

	public BillingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
	
	} 
      //Billing
    	
		@FindBy(xpath = "//input[@id='BillingNewAddress_FirstName']")
	    WebElement billingFirstName;

	    @FindBy(xpath = "//input[@id='BillingNewAddress_LastName']")
	    WebElement billingLastName;

	    @FindBy(xpath = "//input[@id='BillingNewAddress_Email']")
	    WebElement billingEmail;

	    @FindBy(xpath = "//select[@id='BillingNewAddress_CountryId']")
	    WebElement billingCountry;

	    @FindBy(xpath = "//select[@id='BillingNewAddress_StateProvinceId']")
	    WebElement billingState;
	    
	    @FindBy(xpath = "//input[@id='BillingNewAddress_City']")
	    WebElement billingCity;

	    @FindBy(xpath = "//input[@id='BillingNewAddress_Address1']")
	    WebElement billingAddress1;

	    @FindBy(xpath = "//input[@id='BillingNewAddress_ZipPostalCode']")
	    WebElement billingZip;

	    @FindBy(xpath = "//input[@id='BillingNewAddress_PhoneNumber']")
	    WebElement billingPhone;

	    @FindBy(xpath ="//button[@onclick='if (!window.__cfRLUnblockHandlers) return false; Billing.save()']")
	    WebElement billingContinueBtn;
	    
	
	 
	 public void fillBillingAddress(String country, String state, String city,String address1, String zip, String phone) {
		 

				new Select(billingCountry).selectByVisibleText(country);
				new Select(billingState).selectByVisibleText(state);
				billingCity.sendKeys(city);
				billingAddress1.sendKeys(address1);
				billingZip.sendKeys(zip);
				billingPhone.sendKeys(phone);
}
	 public void clickBillingContinue() {
	        billingContinueBtn.click();
	    }
	
	
	
}
