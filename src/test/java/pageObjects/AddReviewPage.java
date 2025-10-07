package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddReviewPage {
    WebDriver driver;

	public AddReviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
}
	@FindBy(xpath = "//a[normalize-space()='Digital downloads']")WebElement category;
	@FindBy(xpath = "//a[normalize-space()='If You Wait (donation)']")WebElement addtocartbtn;
	@FindBy(xpath = "//a[normalize-space()='Add your review']")WebElement addreview;
	@FindBy(xpath = "//input[@id='AddProductReview_Title']")WebElement reviewtitle;
	@FindBy(xpath = "//textarea[@id='AddProductReview_ReviewText']")WebElement reviewtext;
	@FindBy(xpath = "//input[@id='addproductrating_5']")WebElement rating;
	@FindBy(xpath = "//button[@id='add-review']")WebElement submit;


	public void clickCategory() {
		category.click();
	}
	
	public void addtocart() {
		addtocartbtn.click();
	}
	
	public void clickAddreview() {
		addreview.click();
	}
	
	public void enterReviewtitle(String title) {
		reviewtitle.sendKeys(title);
	}
	
	public void enterReviewtext(String text) {
		reviewtext.sendKeys(text);
	}
	
	public void chooseRating() {
		rating.click();
	}
	
	public void clickSubmit() {
		submit.click();
	
	
	}
	}