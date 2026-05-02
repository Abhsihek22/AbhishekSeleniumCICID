package abhishekgalindeacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import abhishekgalindeacademy.abstractcomponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// PageFactory

	@FindBy(xpath = "//li[@class='totalRow']/button[contains(@class,'btn btn-primary')]")
	WebElement checkoutEle;

	/*
	 * @FindBy(xpath = "//div[@class='cartSection']/h") List<WebElement>
	 * cartProducts;
	 */
	
	@FindBy(xpath = "//div[@class='cartSection']//h3")
	List<WebElement> cartProducts;

	
	By checkoutBtn = By.xpath("//li[@class='totalRow']/button[contains(@class,'btn btn-primary')]");

	/*
	 * public Boolean VerifyProductDisplay(String productName) { Boolean match =
	 * cartProducts.stream().anyMatch(cartProduct ->
	 * cartProduct.getText().equals(productName)); return match;
	 * 
	 * }
	 */
 
 public Boolean VerifyProductDisplay(String productName) {
	 Boolean match =  cartProducts.stream()
	        .anyMatch(cartProduct -> cartProduct.getText().toLowerCase().contains(productName.toLowerCase().trim()));
	 return	match;
 }
 
 
 public CheckOutPage goToCheckOut()
 {
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(checkoutEle));
	 checkoutEle.click();
	 return new CheckOutPage(driver);
	  
 }


 
	
}
