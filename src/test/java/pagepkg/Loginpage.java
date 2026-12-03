package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
WebDriver driver;
	
	@FindBy(name="user-name")
	WebElement Username;
	@FindBy(name="password")
	WebElement Passwrd;
	@FindBy(xpath="//*[@id=\"login-button\"]")
	WebElement loginbtn; //login page locators
	
	public Loginpage(WebDriver driver)  //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void setValues(String username, String password) //login method
	{
		Username.sendKeys(username);
		Passwrd.sendKeys(password);
	}
	public void login()
	{
		loginbtn.click();
	}
	
	}
