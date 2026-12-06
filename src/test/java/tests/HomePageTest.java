package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailPage;

public class HomePageTest extends BaseTest{
	
  @Test
  public void homepagetest() {
	  
	  HomePage homepage = new HomePage(driver);
	  homepage.clickProduct();	  
	  
  } 
    
}
