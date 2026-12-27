package com.selenium.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SeleniumPageObjectModel {

	WebDriver driver;
	public  SeleniumPageObjectModel(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	//Login page
	@FindBy(xpath="//*[@id='username']")
	private WebElement user;//1
	@FindBy(xpath="//*[@id='password']")//id
	private WebElement password;
	@FindBy(xpath="//*[@type='submit']")
	private WebElement login;
	//logOut page
	@FindBy(xpath="//*[@id='logoutButton']")
	private WebElement logOut;
	
	//Account btn
	@FindBy(xpath="//*[@id='accountButton']")
	private WebElement accountBtn;
	
	//Account table
	//rows
	@FindBy(xpath="//table/tbody/tr")
	private List<WebElement> rows;//multiple
	
	
	public WebElement getUser() {//
		return user;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	public WebElement getLogOut() {
		return logOut;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAccountBtn() {
		return accountBtn;
	}
	public List<WebElement> getRows() {
		return rows;
	}
	
	
	
	
	
	
	

}
