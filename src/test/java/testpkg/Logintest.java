package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Cartpage;
import pagepkg.Checkoutpage;
import pagepkg.Finishpage;
import pagepkg.Loginpage;
import pagepkg.Productpage;

public class Logintest extends Baseclass{
	@Test
	public void testSaucedemo()
	{
		Loginpage ob=new Loginpage(driver);
		ob.setValues("standard_user","secret_sauce");
		ob.login();
		//driver.navigate().back();
	
   String acturl=driver.getCurrentUrl();
	String expurl="https://www.saucedemo.com/inventory.html";
	Assert.assertEquals(expurl, acturl);
	System.out.println("current url:"+ acturl);
	
	 String actTtl=driver.getTitle();
		String expTtl="Swag Labs";
		Assert.assertEquals(expTtl, actTtl);
		System.out.println("current title:"+ actTtl);
		
		Productpage p=new Productpage(driver);
		p.productTextDisplayed();
		p.addToCartClick();
		p.cartIconClick();
		
		Cartpage c=new Cartpage(driver);
		c.yourCartTextDisplayed();
		c.checkoutClick();
		
		Checkoutpage ch=new Checkoutpage(driver);
		ch.enterFirstName("Aswani");
		ch.enterLastName("p k");
		ch.enterZipCode("123456");
		ch.continueClick();
		
		Finishpage f=new Finishpage(driver);
		f.finishClick();
		}

}
