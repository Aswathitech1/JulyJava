package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBPageUsingPageFactory {
	
	WebDriver driver;
	
	//Using page-factory
	//create object repository
	
	@FindBy(name = "email" )
	WebElement Email;
	@FindBy(name = "pass")
	WebElement Pass;
	@FindBy(xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]")
	WebElement Login;
	
	//create constructor
	public FBPageUsingPageFactory(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}

	//Action Methods
	public void setValues(String UN, String PSWD) {
		Email.sendKeys(UN);
		Pass.sendKeys(PSWD);
	}
	
	public void login() {
		Login.click();
	}
}
