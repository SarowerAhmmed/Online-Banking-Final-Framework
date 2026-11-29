package com.aooplication.modules;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Account extends Login {// extends = make relation -> inheritance
	WebDriver driver;
	SeleniumPageObjectModel pom;

	public void getAccount() {
		Login ac11 = new Account();// 2nd child= good (child & Parent go to mall = who pay)
		driver = ac11.getLogin();
		pom= new SeleniumPageObjectModel(driver);
		// account code
		pom.getAccountBtn().click();
	}// end

	public void accountTable() {
		// Locate all table rows
        List<WebElement> rows = driver.findElements(
                By.xpath("//table//tr"));

        // Loop through rows, skip header
        for (int i = 1; i < rows.size(); i++) {

            List<WebElement> columns = rows.get(i)
                    .findElements(By.xpath("./td"));

            if (columns.size() >= 3) {

                String accountNumber = columns.get(0).getText().trim();
                String accountType = columns.get(1).getText().trim();
                String balance = columns.get(2).getText().trim();

                System.out.println("Account Number: " + accountNumber);
                System.out.println("Account Type: " + accountType);
                System.out.println("Balance: " + balance);

                System.out.println("----------------------");
            }
        }
		
	}
		

}
