package org.xyz.automation;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleMouseKeyboard {

	WebDriver driver;

	@BeforeMethod(enabled = false)
	public void openBrowser() {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();

		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Rediffmail - Free Email for Login with Secure Access");
	}

	@AfterMethod
	public void closeBrowser() {
		driver.quit(); // close multiple windows
	}

	@Test(enabled = false)
	public void handleKeyboard() throws InterruptedException {

		driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();
		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("Raksha");
		driver.findElement(By.cssSelector("[placeholder='Enter Rediffmail ID']")).sendKeys("mailmeraksha123");
		driver.findElement(By.cssSelector("[placeholder='Enter password']")).sendKeys("raksha123!");

		Select countryDropdown = new Select(driver.findElement(By.id("country")));
//		// country is the id of the country dropdown, use By.id to locate it
//		// select is the tag, shows a list of options, so use Select class to handle it
//
		countryDropdown.selectByVisibleText("United States");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		countryDropdown.selectByVisibleText("India");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.textToBePresentInElement(
				driver.findElement(By.xpath("//select[contains(@name,'city')]")), "Bangalore")); // wait until city
																									// dropdown is
																									// populated with
																									// "Bangalore"

		// wait.until(d ->
		// d.findElement(By.xpath("//select[contains(@name,'city')]")).isDisplayed());
		// wait until city dropdown is displayed

		Select city = new Select(driver.findElement(By.xpath("//select[contains(@name,'city')]")));
		city.selectByVisibleText("Bangalore");
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		// check box won't be clicked until we scroll down -
		// ElementClickInterceptedException
		// Click Female radio button to move away from City Dropdown, and the use
		// Actions class to scroll down
		// Assertion Errors, NoSuchElementException, IndexOutOfBoundException - so far
		// all these
		driver.findElement(By.xpath("//label[text()='Female']")).click();
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.PAGE_DOWN).perform();

		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		/****
		 * // using Actions class to handle keyboard events, without element locator,
		 * just // send keys to the active element Actions actions = new
		 * Actions(driver); actions.sendKeys("testuser").perform();
		 * Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		 * 
		 * // press Ctrl + a and delete the text in the active element
		 * actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
		 * // can use // Keys.BACK_SPACE Thread.sleep(Duration.ofSeconds(2)); // wait
		 * for 2 seconds
		 * 
		 * actions.sendKeys(Keys.TAB).perform();
		 * actions.sendKeys("testpassword").perform();
		 * Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		 * actions.sendKeys(Keys.ENTER).perform();
		 ****/
	}

	@Test
	public void handleMouse() throws Exception {
		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.navigate().to("https://www.rediff.com/");
		driver.manage().window().maximize();

		Actions actions = new Actions(driver);
		actions.moveToElement(driver.findElement(By.xpath("//button[text()='News']"))).click();
		Thread.sleep(Duration.ofSeconds(5)); // wait for 2 seconds

		actions.click(driver.findElement(By.xpath("//a[text()='News']"))).perform();
		Thread.sleep(Duration.ofSeconds(5)); // wait for 2 seconds

		// scroll to footer and click on link
//		actions.scrollToElement(driver.findElement(By.xpath("//span[text()=' India Ltd. All rights reserved.']")))
//				.perform();
//		Thread.sleep(Duration.ofSeconds(5)); // wait for 2 seconds

		// click on link which opens in new window
		// driver.getWindowHandles().forEach(handle ->
		// driver.switchTo().window(handle));

		Set<String> windowIds = driver.getWindowHandles();
		String parentWindowId = driver.getWindowHandle();
		System.out.println("Parent Window ID: " + parentWindowId);
		System.out.println("All Window IDs: " + windowIds);

//		Iterator<String> itr = windowIds.iterator();
//		String win1 = itr.next();
//		String win2 = itr.next();
//		System.out.println(win1);
//		System.out.println(win2);
//		driver.switchTo().window(win2);

//		for (String windowId : windowIds) {
//			if (!windowId.equals(parentWindowId)) {
//				driver.switchTo().window(windowId);
//				System.out.println("Switched to new window with ID: " + windowId);
//				System.out.println("New Window Title: " + driver.getTitle());
//				driver.close(); // close the new window
//				System.out.println("Closed new window with ID: " + windowId);
//			}
//		}
//
//		driver.switchTo().window(parentWindowId);
//		System.out.println("Switched back to parent window with ID: " + parentWindowId);
//		System.out.println("Parent Window Title: " + driver.getTitle());
	}

}
