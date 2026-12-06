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

public class ProductListTest extends BaseTest{
  
	  @Test
	  public void productdetailspagetest() throws InterruptedException {
		  
		  HomePage homepage = new HomePage(driver);
		  homepage.clickProduct();	
		  
		  ProductDetailPage productdetailpage = new ProductDetailPage(driver);
		  productdetailpage.clickAddToCartButton();
		  Thread.sleep(2000);
		  productdetailpage.acceptAlert();
		  productdetailpage.clickCartLink();
		  
		  CartPage cartpage = new CartPage(driver);
		  cartpage.clickPlaceOrderButton();
		  
	  } 

	
	
}
