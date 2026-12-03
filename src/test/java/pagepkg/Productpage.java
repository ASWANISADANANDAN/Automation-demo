package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement producttext;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")
	WebElement addtocart;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement carticon; //product page
	
	public Productpage(WebDriver driver)  //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public String getTitle() //get title
	{
		return driver.getTitle();
		
	}
	public String getCurrentUrl() //get current url
	{
		return driver.getCurrentUrl();
	}
	public boolean productTextDisplayed()
	{
		return producttext.isDisplayed();
	}
	
	public void addToCartClick()
	{
		addtocart.click();
	}
	public void cartIconClick()
	{
		carticon.click();
	}

}
