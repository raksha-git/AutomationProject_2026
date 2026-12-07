package org.xyz.automation;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleAlertsFrames {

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
	public void closeBrowser() throws InterruptedException {
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds

		driver.quit(); // close multiple windows
	}

	@Test

	public void handleAlerts() throws InterruptedException, IOException {

		EdgeOptions options = new EdgeOptions();
		options.addArguments("inprivate");
		driver = new EdgeDriver(options);

		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();

		driver.findElement(By.name("proceed")).click(); // click on proceed button to trigger alert
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.alertIsPresent()); // wait until alert is present
		Thread.sleep(Duration.ofSeconds(2)); // wait for 2 seconds
		driver.switchTo().alert().accept(); // accept the alert

		CaptureScreenshot.testResults(driver, "test1.png");

	}

	@Test
	public void handleFrames() throws IOException {

		driver = new ChromeDriver();
		driver.get("https://demoqa.com/frames");
		driver.manage().window().maximize();

		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		driver.switchTo().frame("frame1");
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());

		CaptureScreenshot.testResults(driver, "test2.png");
	}

}
