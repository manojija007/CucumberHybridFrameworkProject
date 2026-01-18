package stepdifination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import junit.framework.Assert;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.CommonUtils;

public class Login {

	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	
	@Given("User has navigated to login page")
	public void user_has_navigated_to_login_page() {
	   
		hp = new HomePage(driver);
		driver = DriverFactory.getDriver();
	    hp.clickOnMyAccount();
	    hp.clickOnLoginPage();
	}

	@When("User enter valid email address {string} into email field")
	public void user_enter_valid_email_address_into_email_field(String emailAddressText) {
	   
		lp = new LoginPage(driver);
	    lp.enterEmailAddress(emailAddressText);
	}

	@When("User enter valid password {string} into password field")
	public void user_enter_valid_password_into_password_field(String passwordText) {
	   
		lp.enterPasswordText(passwordText);
	    
	}

	@When("User click on Login button")
	public void user_click_on_login_button() {
	   
	    lp.clickLoginBtn();
	}

	@SuppressWarnings("deprecation")
	@Then("Useer should get successfully logged in")
	public void useer_should_get_successfully_logged_in() {
		
		AccountPage accountPage = new AccountPage(driver);
		Assert.assertTrue(accountPage.displayAccountPageAfterLogin());
		
	    
	}

	@When("User enter Invalid email address {string} into email field")
	public void user_enter_invalid_email_address_into_email_field() {
	   
		lp = new LoginPage(driver);
	    lp.enterEmailAddress(CommonUtils.getEmailWithTimeStamp());
	}

	@When("User enter invalid password {string} into password field")
	public void user_enter_invalid_password_into_password_field(String invalidPasswordText) {
	   
		lp.enterPasswordText(invalidPasswordText);
	    
	}

	@Then("User should get a proper warning message about credentials mismatch")
	public void user_should_get_a_proper_warning_message_about_credentials_mismatch() {
	   
	   Assert.assertTrue(lp.getWarningMessage().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("User do not enter email address into email field")
	public void user_do_not_enter_email_address_into_email_field() {
	   
		lp.enterEmailAddress("");
	    
	}

	@When("User do not enter password into password field")
	public void user_do_not_enter_password_into_password_field() {
		
		lp.enterPasswordText("");
	}
}
