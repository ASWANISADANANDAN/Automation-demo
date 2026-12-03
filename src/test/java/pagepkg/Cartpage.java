package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement yourcarttext;
	@FindBy(id="checkout")
	WebElement checkoutbtn; //cart page
	
	public Cartpage(WebDriver driver)  //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public boolean yourCartTextDisplayed()
	{
		return yourcarttext.isDisplayed();
	}
	public void checkoutClick()
	{
		checkoutbtn.click();
	}

}
