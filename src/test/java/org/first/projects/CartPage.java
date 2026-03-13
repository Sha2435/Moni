package org.first.projects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public CartPage() {
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	@FindBy(xpath="(//button[@type='button'])[4]")
	private WebElement count;
	public WebElement getcount() {
		return count;
	}
	
	@FindBy(xpath="((//button[@type='button'])[9])")
	private WebElement checkout;
	public WebElement getcheckout() {
		return checkout;
	}
	
	@FindBy(xpath="//span[contains(text(),'Sign me')]")
	private WebElement box;
	public WebElement getbox() {
		return box;
	}
	
	@FindBy(xpath="(//input[@name='name']")
	private WebElement fullname;
	public WebElement getfullname() {
		return fullname;
	}

//	@FindBy(xpath="//select[@name='country']")
//	private WebElement country;
//	public WebElement getcountry() {
//		return country;
//	}
//	
//	@FindBy(xpath = "//option[text()='Finland']")
//	private WebElement choose;
//	public WebElement getchoose() {
//		return choose;
//	}
}
