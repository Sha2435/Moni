package org.first.projects;

import org.openqa.selenium.By;            //element locate pana
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;     //browser control use
import org.openqa.selenium.WebElement;     
import org.openqa.selenium.chrome.ChromeDriver;   
import org.openqa.selenium.edge.EdgeDriver;       
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;     //browser driver automatially download 

public class BaseClass {
	protected static WebDriver driver;   //webdriver access
	static Actions a;       
	public static void browserLaunch(String browser) {     //Browselaunch
		if(browser.equalsIgnoreCase("chrome")) {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("edge")){
			WebDriverManager.edgedriver().setup();
			driver =new EdgeDriver();
		}
		
		else if(browser.equalsIgnoreCase("firefox")){
			WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();
		}
		else {
			System.err.println("Invalid Browser");
			System.exit(0);
		}
	}
	//url launch
	public static void urlLaunch(String url) {
		driver.get(url);
	}
	//maximize
	public static void max() {
		driver.manage().window().maximize();
	}
	//sigin button
	public static void signIn(String sign) {
		a=new Actions(driver);
	    a.moveToElement(driver.findElement(By.xpath(sign))).click().perform();
	}
	//login button
	public static void logIn(String log) {
		a=new Actions(driver);
	    a.moveToElement(driver.findElement(By.xpath(log))).click().perform();
	}
	
	public static void scroll(WebElement e) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", e);
	}
}
