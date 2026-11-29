package com.manage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	 
	public static WebDriver getBrowser(String browserName) {
		WebDriver driver = null;
		if(browserName.equalsIgnoreCase("Chrome")) {//start
			 driver = new ChromeDriver();
		}//end
		if(browserName.equalsIgnoreCase("Safari")) {
			 driver = new SafariDriver();
		}
		if(browserName.equalsIgnoreCase("IE")) {
			 driver = new InternetExplorerDriver();
		}
		if(browserName.equalsIgnoreCase("EDGE")) {
			 driver = new EdgeDriver();
		}
		return driver;
	}//end

}
