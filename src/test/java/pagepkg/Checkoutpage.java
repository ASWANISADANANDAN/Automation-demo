package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
	WebDriver driver;
	
	@FindBy(id="first-name")
	WebElement firstname;
	@FindBy(id="last-name")
	WebElement lastname;
	@FindBy(id="postal-code")
	WebElement zipcode;
	@FindBy(id="continue")
	WebElement continuebtn; //checkout page
	
	public Checkoutpage(WebDriver driver)  //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void enterFirstName(String fname)
	{
		firstname.sendKeys(fname);
	}
	public void enterLastName(String lname)
	{
		lastname.sendKeys(lname);
	}
	public void enterZipCode(String zip)
	{
		zipcode.sendKeys(zip);
	}
	public void continueClick()
	{
		continuebtn.click();
	}
}
