package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	static Properties prop = new Properties();
	
	public static String readConfig(String key) throws IOException
	{
		
		FileReader fr = new FileReader("F:\\APITesting\\IshpreetPOM\\src\\test\\resources\\config.properties");
		prop.load(fr);
		return prop.getProperty(key);
	}

}
