package abhishekgalindeacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abhishekgalindeacademy.abstractcomponents.AbstractComponent;

public class OrderPage extends AbstractComponent{

	
	WebDriver driver;

	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// PageFactory

	@FindBy(xpath = "//tbody/tr/td[2]")
	private List<WebElement> productnames;
	
	
	public Boolean VerifyOrderDisplay(String productName)
	{
		Boolean match=productnames.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		return match;
		
	}

}
