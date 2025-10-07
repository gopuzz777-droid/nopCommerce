package testBase;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {


//declare driver variables
public WebDriver driver;


@BeforeClass
@Parameters("br")

public void setup(@Optional("chrome")String br) {
	  WebDriverManager.chromedriver().setup();


	

		
	 driver = new ChromeDriver();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
     driver.get("https://demo.nopcommerce.com/");
	driver.manage().window().maximize();

}



@AfterClass
public void tearDown() throws InterruptedException {
	Thread.sleep(3000);
	 if (driver != null) {
	driver.quit();
	 }

}

//Method for random string generation
	public String randomString() {
	String generatedString=RandomStringUtils.randomAlphabetic(5).toLowerCase();
		System.out.println("the generated string is :"+generatedString);
	return generatedString+"@gmail.com";

	}
	
}