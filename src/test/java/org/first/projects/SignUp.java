package org.first.projects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUp{
	public SignUp() {
		PageFactory.initElements(BaseClass.driver,this);
		}
		
		@FindBy(name="email")
		private WebElement email;
		public WebElement getemail() {
			return email;
		}
		
		@FindBy(name="username")
		private WebElement user;
		public WebElement getuser() {
			return user;
		}
		
		@FindBy(name="password")
		private WebElement pass;
		public WebElement getpass() {
			return pass;
		}
		
		@FindBy(name="subscribe")
		private WebElement check;
		public WebElement getcheck() {
			return check;
		}
		
		@FindBy(xpath = "(//button[@type='submit'])[2]")
		private WebElement button;
		public WebElement getbutton() {
			return button;
		}
		

}
