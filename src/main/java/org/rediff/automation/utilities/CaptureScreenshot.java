package org.rediff.automation.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot {

	public static void testResults(WebDriver driver, String fileName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;

		File f = ts.getScreenshotAs(OutputType.FILE); // java file location

		File fd = new File("./screenshot/sprint1/" + fileName); // physical destination, commons IO mvnrepo artifact

		FileUtils.copyFile(f, fd);
	}

}
