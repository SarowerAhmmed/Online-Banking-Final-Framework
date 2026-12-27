package com.interview.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandleGoogle {
	
	@Test
	public void getHandleGoogle() {
		
		//open a browser & go to google
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		WebElement search = driver.findElement(By.xpath("//*[@class='gLFyf']"));
		search.click();
		search.sendKeys("Iphone");
		
		// read all options in the search
		
		//*[@class='wM6W7d']
		//*[@class='mkHrUc']//li
		
		List<WebElement> searchOptions =driver.findElements(By.xpath("//*[@class='wM6W7d']"));
		// 1st = loop ==> get(index).getText()
		
		for(int i=0;i<searchOptions.size();i++) {
			System.out.println(searchOptions.get(i).getText());
		}
	
	
	}

}
