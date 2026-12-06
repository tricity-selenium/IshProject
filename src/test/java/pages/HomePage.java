package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	//Page Elements // Page Methods/action //Page Construtor
	//WebElement product = driver.findElement(By.linkText("Samsung");
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Samsung galaxy s6") 
	WebElement product;
	
	
	public void clickProduct()
	{
		product.click();
	}
	
	
}
