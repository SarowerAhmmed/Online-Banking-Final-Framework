package com.interview.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Practice2 {

	@Test
	public void getTest() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https:www.amazon.com");
		driver.navigate().to("https:www.costco.com");
		//*[@id='Home_Ancillary_4']
		WebElement optical = driver.findElement(By.xpath("//*[@id='Home_Ancillary_4']"));
		
		Actions act= new  Actions(driver);
		act.moveToElement(optical).build().perform();
		
	}
	
}
