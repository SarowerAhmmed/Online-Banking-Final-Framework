package com.interview.selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReviewClassCosingPractice {
	
	public static void main(String[] args) {
		
		//selenium 4
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https:www.amazon.com");
		driver.navigate().to("file:///C:/Users/sarow/OneDrive/Desktop/Banking%20Application/Batch%2035/Statements/dev_online%20Banking%20monthly_yearly%20statement.html");
		//implicit wait =HTML
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		// pageload timeout = graphics
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));
		//userName
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch35");
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("student123@");
		driver.findElement(By.xpath("//*[@type='submit']")).click();
		
		// explicit wait for account==> WebDriver wait
		WebElement accountButton =driver.findElement(By.xpath("//*[text()='Account']"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(accountButton));
		// if found account then immediately move to next code
		//if not found then max wait 30 seconds ==> then it will tell no such element exception
		
		//Account
		driver.findElement(By.xpath("//*[text()='Account']")).click();
		
		//WebTable row+ List of web element
		List<WebElement> rows =driver.findElements(By.xpath("//table/tbody/tr"));//2
		// count total number of a list = listName.size()
		// each value from a java list = listName.get(index);
		// Selenium how to read text from a xpath or locator = getText()
		for(int i =0;i<rows.size();i++) {	
			System.out.println("Row Values = "+rows.get(i).getText());
		}
		
		//WebTable column+ List of web element
				List<WebElement> columns =driver.findElements(By.xpath("//table/tbody/tr/td"));//2
				// count total number of a list = listName.size()
				// each value from a java list = listName.get(index);
				// Selenium how to read text from a xpath or locator = getText()
				for(int i =0;i<columns.size();i++) {	
					System.out.println("Column value = "+columns.get(i).getText());
				}
				
		List<WebElement> statment =driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));//2
		for(int i =0;i<statment.size();i++) {	
			System.out.println("Statement value = "+statment.get(i).getText());
		}				
		
		
	}

}
