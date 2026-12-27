package com.interview.selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class HandleAmazone {

	@Test
	public void getAmazone() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.costco.com/");
		driver.manage().window().maximize();
		// Q1 = find out how many options there
		// Q2 = find all menu option
		// Q3 = check optical is there in the options
		// Q4 = if optical there then mouse hover it
		//Q5= click sun glasses

		List<WebElement> menuOptions = driver.findElements(By.xpath("//*[@class='nav-item']"));

		System.out.println("Total menu options count = " + menuOptions.size());

		for (int i = 0; i < menuOptions.size(); i++) {

			System.out.println("Each options name = " + menuOptions.get(i).getText());
			if (menuOptions.get(i).getText().contains("Optical")) {
				System.out.println("Found optical");
				// color or high light =JSE
				((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'",
						menuOptions.get(i));

				driver.navigate().refresh();
				menuOptions = driver.findElements(By.xpath("//*[@class='nav-item']"));
				// wait=Explicit

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				wait.until(ExpectedConditions.elementToBeClickable(menuOptions.get(i)));

				Actions act = new Actions(driver);
				act.moveToElement(menuOptions.get(i)).build().perform();
				try {
					Thread.sleep(3000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			List<WebElement> subItems =	driver.findElements(By.xpath("//*[@class='sub-item']"));
				System.out.println("Sub Items count = "+subItems.size());
			for(int j=0;j<subItems.size();j++) {
				
				System.out.println(subItems.get(j).getText());
				if(subItems.get(j).getText().contains("Sunglasses")) {
					System.out.println("Found sun glasses......... click now");
					
					wait.until(ExpectedConditions.elementToBeClickable(subItems.get(j)));
		
					
					//subItems.get(j).click();
					
					JavascriptExecutor executor = (JavascriptExecutor)driver;
					executor.executeScript("arguments[0].click();", subItems.get(j));
				}
			}
			
				
			}

		}

	}

}
