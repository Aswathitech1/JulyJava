package testpkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagepkg.FBPageUsingPageFactory;

public class FBTestPF {
	WebDriver driver;
	String pageUrl = "https://www.facebook.com";
	
	@BeforeTest
	public void envSetUp() {
		driver = new ChromeDriver();
		driver.get(pageUrl);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test
	public void loginValidation() {
		FBPageUsingPageFactory fb = new FBPageUsingPageFactory(driver);
		fb.setValues("anu123@gmail.com", "anu@123");
		fb.login();
		
	}
}
