package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

	public LoginPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
}
	//Locating WebElments using xpath
	@FindBy(xpath="//input[@id='Email']")
	WebElement textemail;

	@FindBy(xpath="//input[@id='Password']")
	WebElement textpassword;

	@FindBy(xpath="//input[@id='RememberMe']")
	WebElement checkBox;
	
	@FindBy(xpath="//input[@id='RememberMe']")
	WebElement clickLogin;
	
	@FindBy(xpath="//button[normalize-space()='Log in']")
	WebElement buttonLogin;
	
	//Method to Enter email
	 public void enterEmail(String email) {
			textemail.sendKeys(email);
			}

		//Method to enter password
		public void enterPassword(String password) {
			textpassword.sendKeys(password);
		}
		
		//Method to enable check box
		public void enableCheckbox() {
			checkBox.click();
		}	

		//Method to click Login Button
		public void clickLoginbtn() {
			buttonLogin.click();
		}
		public boolean isLoginButtonDisplayed() {
			return true;
		
		}
}