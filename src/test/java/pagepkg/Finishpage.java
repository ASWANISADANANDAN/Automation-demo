package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Finishpage {
	WebDriver driver;
	
	@FindBy(id="finish")
	WebElement finishbtn; //finish page
	
	public Finishpage(WebDriver driver)  //constructor
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void finishClick()
	{
		finishbtn.click();
	}

}
