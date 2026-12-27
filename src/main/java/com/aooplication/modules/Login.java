package com.aooplication.modules;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Login {//properties =getLogin() 

	// Basic Selenium login code
	public WebDriver getLogin() throws InterruptedException  {
		WebDriver driver =DriverManager.getBrowser("Edge");//1
		driver.manage().window().maximize();

		driver.get(BaseConfig.getConfig("URL"));//2
		
		
	
		//SeleniumPageObjectModel pom = new SeleniumPageObjectModel(driver);
		//3
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_Valid"));
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		jsExecutor.executeScript("arguments[0].style.border='2px solid red'", new SeleniumPageObjectModel(driver).getUser()); 
		Thread.sleep(5000);
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD_Valid"));  
		jsExecutor.executeScript("arguments[0].style.border='2px solid yellow'", new SeleniumPageObjectModel(driver).getPassword()); 
		Thread.sleep(5000);
		jsExecutor.executeScript("arguments[0].style.border='2px solid blue'", new SeleniumPageObjectModel(driver).getLogin()); 
		Thread.sleep(5000);
		new SeleniumPageObjectModel(driver).getLogin().click();
		//4
		boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

		SoftAssert sa = new SoftAssert();
		sa.assertEquals(logOutBtnIsDisplayed, logOutBtnIsDisplayed);
		sa.assertAll();

		//driver.quit();
		return driver;
	}

}
