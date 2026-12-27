package com.util;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HighLighter {//JavascriptExecutor
	
	public static void getColor(WebDriver driver,WebElement element){
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		jsExecutor.executeScript("arguments[0].style.border='2px solid red'", element); 
	}
	
	public static void getColor(WebDriver driver,WebElement element,String color){
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;  
		jsExecutor.executeScript("arguments[0].style.border='2px solid "+color+"'", element); 
	}
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		WebElement user = driver.findElement(By.xpath(""));
		getColor(driver,user);
		getColor(driver,user,"green");
	}

}
