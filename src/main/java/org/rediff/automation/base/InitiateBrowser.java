package org.rediff.automation.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.rediff.automation.utilities.ConfigDataProperties;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InitiateBrowser {
	public WebDriver driver;

	@BeforeMethod
	public void launchBrowser() throws Exception {
		System.out.println("Launching Browser");

		if (ConfigDataProperties.read_configData("BrowserName").equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (ConfigDataProperties.read_configData("BrowserName").equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (ConfigDataProperties.read_configData("BrowserName").equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (ConfigDataProperties.read_configData("BrowserName").equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else {
			System.out.println("Invalid Browser Name as Input. Launching Chrome Browser as Default");
			driver = new ChromeDriver();
		}
		driver.get(ConfigDataProperties.read_configData("ApplicationURL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	}

	@AfterMethod
	public void closeBrowser() {
		System.out.println("Closing Browser");
		driver.quit();
	}

}
