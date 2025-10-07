package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewsPage {
    WebDriver driver;

	public NewsPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
}
	@FindBy(xpath = "//a[normalize-space()='View News Archive']")WebElement viewnews;
	@FindBy(xpath = "//a[normalize-space()='details']")WebElement newsdetails;
	@FindBy(xpath = "//input[@id='AddNewComment_CommentTitle']")WebElement texttitle;
	@FindBy(xpath = "//textarea[@id='AddNewComment_CommentText']")WebElement textcomment;
	@FindBy(xpath = "//button[@name='add-comment']")WebElement submitComment;

	
	public void addCommentToNews() {
        // Click “View News Archive”
        viewnews.click();
        
	}
	public void clickNewsdetails() {
	newsdetails.click();

	}
	
    // Enter title and comment
	public void enterText(String title) {
    texttitle.sendKeys(title);

	}
	public void enterComment( String comment) {
    textcomment.sendKeys(comment);

	}
	public void newComment() {
    submitComment.click();
}
}


