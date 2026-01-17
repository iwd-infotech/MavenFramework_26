package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import core.StepBaseClass;
import utilityFile.CommonFunctions;

public class LoginPage extends StepBaseClass{
	
	CommonFunctions commonFunction = new CommonFunctions();
	
	@FindBy(xpath = "//*[@id='username']")
	WebElement usename_Textbox;
	
	@FindBy(xpath = "//*[@name='password']")
	WebElement password_Textbox;
	
	@FindBy(xpath = "//*[@id='submit']")
	WebElement login_Button;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public void loginMethod() {
		commonFunction.sendKeysWebElement(usename_Textbox, "student");
		commonFunction.sendKeysWebElement(password_Textbox, "Password123");
		commonFunction.clickOnWebElement(login_Button, 5);
		
	}
	
}
