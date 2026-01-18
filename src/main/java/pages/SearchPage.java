package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {

	WebDriver driver;
	
	
	public SearchPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[contains(@class,'btn-default')][1]")
	private WebElement clickSearchBtn;
	
	@FindBy(xpath="//a[text()='HP LP3065']")
	private WebElement validProductDisplay;
	
	@FindBy(xpath="//input[@name='search']")
	private WebElement invalidProduct;
	
	@FindBy(xpath="//input[@id='button-search']/following-sibling::p\")).getText()")
	private WebElement displayNoProductMessage;
	
	public void getClickSearchButton() {
		clickSearchBtn.click();
	}
	public boolean getValidProductDisplay() {
		return validProductDisplay.isDisplayed();
	}
	public void enterInvalidProduct(String invalidProducts) {
		invalidProduct.sendKeys(invalidProducts);
	}
	public String getNoProductMessage() {
		return displayNoProductMessage.getText();
	}
}
