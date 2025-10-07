package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	 WebDriver driver; 
	public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
}
//Locating elements using xpath
	
	@FindBy(xpath="//input[@id='small-searchterms']")WebElement searchbar;
	
	@FindBy(xpath="//input[@id='small-searchterms']")WebElement textsearch;
	
	@FindBy(xpath="//button[normalize-space()='Search']")WebElement searchbutton;


	public void clickSearchbar(){
		searchbar.click();
		}
	
	public void textSearch(String search){
		textsearch.sendKeys(search);
	}
	
	public void clickSearchbutton(){
		searchbutton.click();
	}

	public String getConfirmMessage() {
		return null;
	}

	public String priceText(){
		return null;
	}
}
