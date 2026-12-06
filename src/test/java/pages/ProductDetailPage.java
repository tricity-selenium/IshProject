package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage {
	
	//Page Element     Page Action    Page Constructor
	
	WebDriver driver;
	
	public ProductDetailPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText="Add to cart")
	WebElement AddToCartButton;
	
	@FindBy(id="cartur")
	WebElement CartLink;
	
	public void clickAddToCartButton()
	{
		AddToCartButton.click();
	}
	
	public void acceptAlert()
	{
	   driver.switchTo().alert().accept();
	}
	
	public void clickCartLink()
	{
		CartLink.click();
	}
	
	

}
