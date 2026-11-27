package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FBPageDetails {
WebDriver driver;
	
	public FBPageDetails(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver  = driver;
	}
	// WebElement Details
	//object repository
	//email
	By email = By.name("email");
	//password
	By pass = By.name("pass");
	//login
	By login = By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]");
	
	//ActionMethods
	public void setValues(String UN,String PSWD) {
		driver.manage.timesout.implicitWait(Duration.ofseconds(10));
		driver.findElement(email).sendKeys(UN);
		driver.findElement(pass).sendKeys(PSWD);	
	}
	
	public void login() {
		driver.findElement(login).click();
	}
}
