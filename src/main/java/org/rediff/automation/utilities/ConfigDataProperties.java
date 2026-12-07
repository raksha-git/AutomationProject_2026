package org.rediff.automation.utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigDataProperties {

	public static String read_configData(String key) throws Exception {
		// Read the config data from the properties file
		// You can use java.util.Properties class to read the properties file
		// Example:
		// Properties prop = new Properties();
		// InputStream input = new FileInputStream("config.properties");
		// prop.load(input);

		FileReader fr = new FileReader("./testdata/config.properties");

		Properties prop = new Properties();
		prop.load(fr);
		return prop.getProperty(key).toString();

	}

	public static String read_elementData(String key) throws Exception {
		// Read the element data from the properties file

		FileReader fr = new FileReader("./testdata/element.properties");

		Properties prop = new Properties();
		prop.load(fr);
		return prop.getProperty(key);

	}

}
