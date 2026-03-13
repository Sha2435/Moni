package org.first.projects;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
//signup functions 
public class MainTest  extends BaseClass{
	@Test(priority=1)    //run first
	public void signup() throws InterruptedException {
		browserLanch("edge");
		urlLaunch("https://www.redbubble.com/");
		max();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

		
		signIn("//span[text()='Signup']");
		
		Thread.sleep(5000);
		SignUp s=new SignUp();
		s.getemail().sendKeys("viji39@gmail.com");
		s.getuser().sendKeys("vije-32");
		s.getpass().sendKeys("Moni@2435");
		
		Actions a = new Actions(BaseClass.driver);   //mouseclick
		a.moveToElement(s.getcheck()).click().perform();
		a.moveToElement(s.getbutton()).click().perform();
		Thread.sleep(2000);
		driver.quit();      //quit
	}
		
	//Login function
	@Test(priority = 2)      //it runs second
	public void login() throws InterruptedException {
		browserLanch("edge");
		urlLaunch("https://www.redbubble.com/");
		max();
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		
		logIn("//span[text()='Login']");
		LoginPage l = new LoginPage();
		l.getemaill().sendKeys("viji39@gmail.com");
		l.getpasss().sendKeys("Moni@2435");
		
		Actions a = new Actions(BaseClass.driver);
		a.moveToElement(l.getbuton()).click().perform();

		Thread.sleep(15000);
		
		String title = driver.getTitle();
		Assert.assertTrue(title.contains("Redbubble"));
	}
	
	//search function
	@Test(priority = 3)
	public void searching() throws InterruptedException {
		SearchPage sp=new SearchPage();
		Thread.sleep(5000);
		sp.getsearch1().sendKeys("T-shirt");
		sp.getsubmit().click();
		Thread.sleep(2000);
		
		//shirt images
		Assert.assertTrue(sp.getshirt().isDisplayed());
		sp.getshirt().click();
		Thread.sleep(2000);
		
		//shirt models
		sp.getfit().click();
		Thread.sleep(2000);
		
		//shirt design to choose
		sp.getdesign().click();
		Thread.sleep(2000);
		
		//pic any picture
		sp.getpic().click();
		sp.getcolor().click();
		Thread.sleep(2000);
		
		//shirt size
		sp.getsize().click();
		
		//add to cart
		sp.getccart().click();
		Thread.sleep(2000);
		
		//view in cart page
		Actions a = new Actions(BaseClass.driver);
		a.moveToElement(sp.getview()).click().perform();
		
	}
	
	@Test(priority=4)
	public void cart() throws InterruptedException {
		CartPage c=new CartPage();
		Thread.sleep(5000);
		c.getcount().click();
		Assert.assertTrue(c.getcheckout().isDisplayed());
		c.getcheckout().click();
		c.getbox().click();
//		c.getfullname().sendKeys("Monisha R");
	}
}