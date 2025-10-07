package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
    WebDriver driver;


    public PaymentPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // Payment method
    @FindBy(xpath = "//*[@id=\"paymentmethod_0\"]")
    WebElement checkMoneyOrder;

    @FindBy(xpath = "//button[@class='button-1 payment-method-next-step-button']")
    WebElement paymentMethodContinueButton;

    // Payment info
    @FindBy(xpath = "//button[@class='button-1 payment-info-next-step-button']")
    WebElement paymentInfoContinue;

    // Confirm order
    @FindBy(xpath = "//button[normalize-space()='Confirm']")
    WebElement confirmOrderButton;

    @FindBy(xpath = "//div[contains(@class,'order-completed')]//div[contains(@class,'title')]")
    WebElement orderCompletion;

     WebDriverWait wait;

    public void initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void choosePaymentMethod() {
        initWait();
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(checkMoneyOrder));
        element.click();
    }

    public void continuePaymentMethod() {
        initWait();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(paymentMethodContinueButton));
        btn.click();
    }

    public void continuePaymentInfo() {
        initWait();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(paymentInfoContinue));
        btn.click();
    }

    public void confirmOrder() {
        initWait();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        btn.click();
    }

    public String getCmsg() {
        return orderCompletion.getText();
    }

}
