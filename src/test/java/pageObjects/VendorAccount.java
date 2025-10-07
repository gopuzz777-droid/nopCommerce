package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VendorAccount {
	 WebDriver driver; 

	public VendorAccount(WebDriver driver) {
        this.driver = driver;
PageFactory.initElements(driver, this);
}
	
	@FindBy(xpath = "//a[normalize-space()='Apply for vendor account']")
	WebElement clickaccount;
	
	@FindBy(xpath = "//input[@id='Name']")
	WebElement entername;
	
	@FindBy(xpath = "//textarea[@id='Description']")
	WebElement enterdescription;
	
	@FindBy(xpath = "//input[@name='uploadedFile']")
	WebElement choosefile;
	
	@FindBy(xpath = "//button[@id='apply-vendor']")
	WebElement submit;
	
	
	public void clickAccount() {
		clickaccount.click();
		
	}
	public void enterName(String name) {
		entername.sendKeys(name);
	}
	
	public void enterDescription(String desc) {
		enterdescription.sendKeys(desc);
	}
	
	public void uploadPicture(String filePath) {
        choosefile.sendKeys(filePath); 
    }
    public void clickSubmit() {
        submit.click();
    }

	}
	
	
	
	
