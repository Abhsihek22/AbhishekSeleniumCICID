package abhishekgalindeacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abhishekgalindeacademy.abstractcomponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// PageFactory

	@FindBy(css = ".mb-3")
	List<WebElement> products;
	

	
	  @FindBy(css = ".ng-animating") 
	  WebElement spinner;
	 

	By productsBy = By.cssSelector(".mb-3");

	By addToCart = By.xpath(".//div[@class='card-body']/button[last()]");
	By toastMessage = By.cssSelector("#toast-container");
	

	public List<WebElement> getProductList() {
		waitfortheElementToAppear(productsBy);
		return products;
	}

	/*
	 * public WebElement getProductByName(String productName) { WebElement prod =
	 * getProductList().stream() .filter(product ->
	 * product.findElement(By.tagName("b")).getText().equals(productName)).findFirst
	 * () .orElse(null); return prod; }
	 */
	
	public WebElement getProductByName(String productName) 
	{ 
		return getProductList().stream()
				.filter(product -> product.findElement(By.tagName("b"))
				.getText().trim().equalsIgnoreCase(productName.trim()))
				.findFirst() .orElse(null); 
		}
	
	public void addProductToCart(String productName)
	{
		
		WebElement prod=getProductByName(productName);
		prod.findElement(addToCart).click();
		waitfortheElementToAppear(toastMessage);
		waitfortheElementToDisappear(spinner);
	}

	
}
