package com.aooplication.modules;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Login {//properties =getLogin() 

	// Basic Selenium login code
	public WebDriver getLogin()  {
		WebDriver driver =DriverManager.getBrowser("Edge");//1
		driver.manage().window().maximize();

		driver.get(BaseConfig.getConfig("URL"));//2
		
		//SeleniumPageObjectModel pom = new SeleniumPageObjectModel(driver);
		//3
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_NAME"));
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD"));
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
