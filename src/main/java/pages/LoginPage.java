package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@id='input-email")
	private WebElement emailField;
	
	@FindBy(xpath="input[@id='input-password']")
	private WebElement passwordField;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement loginBtn;	
	
	@FindBy(xpath="//div[contains(@class'alert-dismissible')]")
	private WebElement warningMessage;
	
	
	public void enterEmailAddress(String emailAddressText) {
		emailField.sendKeys(emailAddressText);
	}
	
	public void enterPasswordText(String passwordText) {
		passwordField.sendKeys(passwordText);
	}
	
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	public String getWarningMessage() {
		
		return warningMessage.getText();
	}
	
	
}
