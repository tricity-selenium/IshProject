package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	//Page Element     Page Action    Page Constructor
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[text()='Place Order']")
	WebElement placeorderbutton;
	
	public void clickPlaceOrderButton()
	{
		placeorderbutton.click();
	}
	
	
	
	

}
