package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	WebDriver driver;
	
	public RegisterPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	private WebElement enterFirstNameField;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	private WebElement enterLastNameField;
	
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement enterEmailField;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	private WebElement enterTelephoneField;
	
	@FindBy(xpath="//input[@id='input-password']")
	private WebElement enterPasswordField;
	
	@FindBy(xpath="//input[@name='agree']")
	private WebElement selectNewLetter;
	
	@FindBy(xpath="//input[@name='agree']")
	private WebElement selectPrivacyPolicy;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement clickContiuneBtn;
	
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")
	private WebElement verfiyWarningMessage;
	
	@FindBy(xpath="//input[@id='input-firstname']/following-sibling::div")
	private WebElement firstNameWarning;
	
	@FindBy(xpath="//input[@id='input-lastname']/following-sibling::div")
	private WebElement lastNameWarning;
	
	@FindBy(xpath="//input[@id='input-email']/following-sibling::div")
	private WebElement emailWarning;
	
	@FindBy(xpath="//input[@id='input-telephone']/following-sibling::div")
	private WebElement telephoneWarning;
	
	@FindBy(xpath="//input[@id='input-password']/following-sibling::div\"")
	private WebElement passwordWarning;
	
	@FindBy(xpath="//p[contains(text(),'created!')]")
	private WebElement accountCreatedMessage;
	
	public void enterFirstName(String firstNameText) {
		enterFirstNameField.sendKeys(firstNameText);
	}	
	public void enterLastName(String lastNameText) {
		enterLastNameField.sendKeys(lastNameText);
	}
	public void enterEmail(String EmailText) {
		enterEmailField.sendKeys(EmailText);
	}
	public void enterTelephone(String telephoneNameText) {
		enterTelephoneField.sendKeys(telephoneNameText);
	}
	public void enterPassword(String passwordNameText) {
		enterPasswordField.sendKeys(passwordNameText);
	}
	public void selectNewsLetters() {
		selectNewLetter.click();
	}	
	public void selectPrivacyPolicys() {
			selectPrivacyPolicy.click();
	}
	public void clickContiuneButton() {
		clickContiuneBtn.click();
	}
	public String getWarningMessage() {
		return verfiyWarningMessage.getText();
	}
	public String getFirstNameWarning() {
		return firstNameWarning.getText();
	}
	public String getLastNameWarning() {
		return lastNameWarning.getText();
	}
	public String getEmailWarning() {
		return emailWarning.getText();
	}
	public String getTelephoneWarning() {
		return telephoneWarning.getText();
	}
	public String getPasswordWarning() {
		return passwordWarning.getText();
	}
	public String getAccountCreatedMessage() {
		return accountCreatedMessage.getText();
	}
}
