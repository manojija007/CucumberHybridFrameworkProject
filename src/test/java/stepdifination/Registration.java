package stepdifination;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import junit.framework.Assert;
import pages.HomePage;
import pages.RegisterPage;
import utils.CommonUtils;

public class Registration {
	
	WebDriver driver;
	WebDriverWait wait;
	RegisterPage rp;
	
	@Given("User navigate to Register account page")
	public void user_navigate_to_register_account_page() {
	    
		driver = DriverFactory.getDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		HomePage hp = new HomePage(driver);
		hp.clickOnMyAccount();
		hp.clickOnRegisterPage();
	}

	@When("User enters the below fields")
	public void user_enters_the_below_fields(DataTable dataTable) {
	    
		Map<String,String> dataMap = dataTable.asMap(String.class,String.class);
		
		rp = new RegisterPage(driver);
		rp.enterFirstName(dataMap.get("firstName"));
		rp.enterLastName(dataMap.get("lastName"));
		rp.enterEmail(CommonUtils.getEmailWithTimeStamp());
		rp.enterTelephone(dataMap.get("telephone"));
		rp.enterPassword(dataMap.get("password"));
	}

	@When("User select privacy policy")
	public void user_select_privacy_policy() {
	    
		rp.selectPrivacyPolicys();
	}

	@When("User click on continue button")
	public void user_click_on_continue_button() {
	    
		rp.clickContiuneButton();
	}

	@Then("User account should get created succesfully")
	public void user_account_should_get_created_succesfully() {
	    
		Assert.assertEquals("Congratulations! Your new account has been successfully created!",rp.getAccountCreatedMessage());
		
	}

	@When("User select Yes for Newsletter")
	public void user_select_yes_for_newsletter() {
	    
		rp.selectNewsLetters();
	}

	@Then("User should get a proper warning message about duplicate email")
	public void user_should_get_a_proper_warning_message_about_duplicate_email() {
	    
	    Assert.assertTrue(rp.getWarningMessage().contains("Warning: E-Mail Address is already registered!"));
	
	}

	@When("User dont enter any details into fields")
	public void user_dont_enter_any_details_into_fields() {
	    
	    //Intentionally kept blank
	}

	@Then("User should get proper warning messages for every mandatory field")
	public void user_should_get_proper_warning_messages_for_every_mandatory_field() {
	    
		Assert.assertTrue(rp.getWarningMessage().contains("Warning: You must agree to the Privacy Policy!"));
		Assert.assertEquals("First Name must be between 1 and 32 characters!",rp.getFirstNameWarning());
		Assert.assertEquals("Last Name must be between 1 and 32 characters!",rp.getLastNameWarning());
		Assert.assertEquals("E-Mail Address does not appear to be valid!",rp.getEmailWarning());
		Assert.assertEquals("Telephone must be between 3 and 32 characters!",rp.getTelephoneWarning());
		Assert.assertEquals("Password must be between 4 and 20 characters!",rp.getPasswordWarning());
		
		
	}
}
