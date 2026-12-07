package org.xyz.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleCalendar {

	WebDriver driver;

	@Test(enabled = false)
	public void calText() throws InterruptedException {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.get("https://practice-automation.com/calendars/");
		driver.manage().window().maximize();
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		WebElement calText = driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]"));
		calText.sendKeys("2026-04-04");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		driver.findElement(By.xpath("//button[contains(@aria-label,'Sat Apr 04 2026')]")).click(); //to close the calendar popup, click
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

	}

	@Test
	public void calIcon() throws InterruptedException {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.get("https://www.agoda.com/");
		driver.manage().window().maximize();
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		driver.findElement(By.cssSelector("[data-selenium='checkInText']")).click();// click on check-in calendar icon, developer has given this value
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		driver.findElement(By.xpath("//div[contains(@aria-label,'Fri Oct 02 2026')]")).click();//From date, click on 2nd October 2026
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		driver.findElement(By.cssSelector("[data-selenium-date='2026-10-04']")).click();//To date, click on 4th October 2026, developer has given this value
		Thread.sleep(Duration.ofSeconds(4)); // wait for 2 seconds

	}

	@AfterMethod
	public void closeBrowser() {
		driver.quit();
	}

}
