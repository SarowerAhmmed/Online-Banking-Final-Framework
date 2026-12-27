package com.cucumber.stepdef;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver;
	@Given("Open the browser")
	public void open_the_browser() {
		driver =DriverManager.getBrowser("Edge");//1
		driver.manage().window().maximize();
  
	    
	}
	@Given("Go to application")
	public void go_to_application() {
	   
		driver.get(BaseConfig.getConfig("URL"));//2
	}
	@When("use able to go login page")
	public void use_able_to_go_login_page() {
	   
	    
	}
	@When("put user {string}")//USER_Valid
	public void put_user(String user) {//feature value = parameter(user=USER_Valid)
		System.out.println("User value from feature ="+user);
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig(user));
	    
	}
	@When("put password {string}")
	public void put_password(String password) {
		System.out.println("Pass value from feature ="+password);
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig(password));
	    
	}
	@When("click login btn")
	public void click_login_btn() {
		new SeleniumPageObjectModel(driver).getLogin().click();
	    
	}
	@Then("user able to validate login success or fail based on {string} and {string}")
	public void user_able_to_validate_login_success_or_fail(String user, String pass) {
		SoftAssert sa = new SoftAssert();
		if(user.contains("Valid") && pass.contains("Valid")) {// logout display
			boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

			
			sa.assertEquals(logOutBtnIsDisplayed, true);
		}else {//invalid or null = alert box  = user or pass wrong
			Alert obj = driver.switchTo().alert();
			String alertText =obj.getText();
			obj.accept();//click ok btn
			sa.assertEquals(alertText, "Invalid username or password");

		}
		
		sa.assertAll();
	}
	
	@Then ("close all browser")
	public void close_all_browser() {
		driver.quit();
	}//login step done
	

@Given("Open browser")
public void open_browser() {
    
    
}

@When("Need Login with valid credential")
public void need_login_with_valid_credential() {
	new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_Valid"));
	JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
	jsExecutor.executeScript("arguments[0].style.border='2px solid red'", new SeleniumPageObjectModel(driver).getUser()); 
	
	new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD_Valid"));  
	jsExecutor.executeScript("arguments[0].style.border='2px solid yellow'", new SeleniumPageObjectModel(driver).getPassword()); 
	
	jsExecutor.executeScript("arguments[0].style.border='2px solid blue'", new SeleniumPageObjectModel(driver).getLogin()); 

	new SeleniumPageObjectModel(driver).getLogin().click();
	//4
	boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

	SoftAssert sa = new SoftAssert();
	sa.assertEquals(logOutBtnIsDisplayed, logOutBtnIsDisplayed);
	sa.assertAll();
    
}

@When("Go to Account page")
public void go_to_account_page() {
	new SeleniumPageObjectModel(driver).getAccountBtn().click();
    
}

@Then("Table display or not")
public void table_display_or_not() {
    
    
}

@Then("Validate test data match with {string},{string},{string}")
public void validate_test_data_match_with(String string, String string2, String string3) {
    
    
}

@Then("Validate test data not match with {string},{string},{string}")
public void validate_test_data_not_match_with(String string, String string2, String string3) {
    
    
}

@Then("Detail staement display or not")
public void detail_staement_display_or_not() {
    
    
}

@Then("Validate data match with {string},{string}")
public void validate_data_match_with(String string, String string2) {
    
    
}

@Then("Validate data not match with {string},{string}")
public void validate_data_not_match_with(String string, String string2) {
    
    
}
@Then ("close all browser")	
public void closeBrowser() {
	driver.quit();
}
}
