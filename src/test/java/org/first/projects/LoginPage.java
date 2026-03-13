package org.first.projects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public LoginPage() {
		PageFactory.initElements(BaseClass.driver,this);
	}
	
	@FindBy(xpath = "//input[@type='text']")
	private WebElement emaill;
	public WebElement getemaill() {
		return emaill;
	}
	
	@FindBy(xpath = "//input[@type='password']")
	private WebElement passs;
	public WebElement getpasss() {
		return passs;
	}
	
	@FindBy(xpath = "(//button[@type='submit'])[2]")
	private WebElement buton;
	public WebElement getbuton() {
		return buton;
	}
	
	
}
