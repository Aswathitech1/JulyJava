package testpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepkg.FBPageDetails;

public class FBTestDetails {
	WebDriver driver;
	String url = "https://www.facebook.com";
	
	@BeforeTest
	public void browserSetUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void pageLoad() {
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@Test
	public void fbLoginValidation() {
		FBPageDetails fbpage = new FBPageDetails(driver);
		
		//call action methods
		fbpage.setValues("abc@gmail.com", "123");
		fbpage.login();
	}
	

}
