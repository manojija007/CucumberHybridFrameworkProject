package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(xpath="//a[text()='Login']")
	private WebElement loginOption;
	
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement loginEmail;
	
	@FindBy(xpath="//a[text()='Register']")
	private WebElement registerOption;
	
	@FindBy(xpath="//input[@name='search']")
	private WebElement searchProductText;
	
	public void clickOnMyAccount() {
			myAccountDropMenu.click();
	}	
	public void clickOnLoginPage() {
			loginOption.click();
	}
	public void loginEmail() {
			loginEmail.click();
	}	
	public void clickOnRegisterPage() {
			registerOption.click();
	}
	public void enterSearchProductText(String enterProductText) {
			searchProductText.sendKeys(enterProductText);
	}
}
