package org.first.projects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	public SearchPage() {
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	@FindBy(name="query")
	private WebElement search1;
	public WebElement getsearch1() {
		return search1;
	}
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement submit;
	public WebElement getsubmit() {
		return submit;
	}
	
	@FindBy(xpath="(//div[@role='button'])[1]")
	private WebElement shirt;
	public WebElement getshirt() {
		return shirt;
	}
	
	@FindBy(xpath="//span[text()='Fitted']")
	private WebElement fit;
	public WebElement getfit() {
		return fit;
	}
	
	@FindBy(xpath="//span[text()='Animals']")
	private WebElement design;
	public WebElement getdesign() {
		return design;
	}
	
	@FindBy(xpath="//span[text()='sneaky cat Fitted T-Shirt']")
	private WebElement pic;
	public WebElement getpic() {
		return pic;
	}
	
	@FindBy(xpath="//label[@title='Black']")
	private WebElement color;
	public WebElement getcolor() {
		return color;
	}
	
	
	@FindBy(xpath="(//input[@name='size'])[1]")
	private WebElement size;
	public WebElement getsize() {
		return size;
	}
	
	@FindBy(xpath="(//button[@type='submit'])[2]")
	private WebElement cart;
	public WebElement getccart() {
		return cart;
	}
	
	@FindBy(xpath="//span[text()='View cart']")
	private WebElement view;
	public WebElement getview() {
		return view;
	}
}
