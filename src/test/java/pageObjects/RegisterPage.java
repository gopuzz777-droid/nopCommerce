package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage  { //define registerpage class
	 WebDriver driver; 
	 
	public  RegisterPage(WebDriver driver) {
	       this.driver = driver;
 PageFactory.initElements(driver, this);
        
}
    // Locates the gender selection field using XPath
	 @FindBy(xpath="//input[@id='gender-female']")WebElement gender;
	 
	// Locates the First Name input field using XPath
     @FindBy(xpath="//input[@id='FirstName']")WebElement firstname;
     
  // Locates the Last Name input field using XPath
     @FindBy(xpath="//input[@id='LastName']")WebElement lastname;
     
     // Locates the Email input field using XPath
     @FindBy(xpath="//input[@id='Email']")WebElement email;
     
     // Locates the company input field using XPath
     @FindBy(xpath="   //input[@id='Company']")WebElement company;

     // Locates the newsletter checkbox using XPath
     @FindBy(xpath="//input[@id='Newsletter']")WebElement newsletter;
     
     //Locates the company name using xpath
     @FindBy(xpath="//input[@id='Company']")WebElement comp;
     
     // Locates the Password input field using XPath
  	 @FindBy(xpath="//input[@id='Password']")WebElement pwd;
  	 
  	 // Locates the Confirm Password input field using XPath
  	 @FindBy(xpath="//input[@id='ConfirmPassword']")WebElement confirmpassword;
  	 
  	 // Locates the Register button using XPath
	 @FindBy(xpath="//button[@id='register-button']")WebElement registerbutton;
	 
	// Locates the confirmation message element using XPath
	 @FindBy(xpath="//div[@class='result']")WebElement confirmmessage;


  	 
  	 // Method to select the Gender
  	 public void clickGender(String female) {
  		 gender.click();
  		 gender.isSelected();
  	 } 
  	 // Method to set the First Name
  	public void setFirstName(String fname) {
        firstname.sendKeys(fname);
  	}
  	// Method to set the Last Name
  	public void setLastName(String lname) {
  	        lastname.sendKeys(lname);
  	}
  	// Method to set the Email
  	public void setEmail(String mail) {
  	    email.sendKeys(mail);
  	}
  	//Mthod to company name
  	public void enterCompany(String company) {
  		comp.sendKeys(company);
  	}
  	//Method to check newsletter box
  	public void checkNewsletter() {
  		newsletter.isSelected();
  		
  	}
  	// Method to set the Password
  	public void setPassword(String pass) {
  	    pwd.sendKeys("gopika@123");
  	}
  	// Method to set the Confirm Password
  	 public void setConfirmPassword(String cpass) {
  	    confirmpassword.sendKeys("gopika@123");
  	 }
  	 // Method to click the Register button
  	 public void clickRegister() {
  	    	registerbutton.click();
  	 }
  // Method to retrieve the confirmation message
  	 public String getConfirmMessage() {
  	    	try {
  	    		return(confirmmessage.getText());// Returns the text of the confirmation message
  	    	}
  	    		catch(Exception e) {
  	    			return(e.getMessage());// Returns the exception message in case of an error
  	    	}
  	 
}}

 
  	