package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.BrowserFactory;
import utilities.ConfigReader;

public class BaseTest {
	
	 protected WebDriver driver;
	
	  @BeforeClass
	  public void setup() throws IOException
	  {
		  //WebDriverManager.chromedriver().setup();
		  //driver = new ChromeDriver();
		  
		  //driver = BrowserFactory.createDriver("chrome");	  
		  driver = BrowserFactory.createDriver(ConfigReader.readConfig("browser"));
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		  
		  //driver.get("https://demoblaze.com/index.html");
		  driver.get(ConfigReader.readConfig("baseurl"));
		  driver.manage().window().maximize();		  
		  
	  }
	  

}
