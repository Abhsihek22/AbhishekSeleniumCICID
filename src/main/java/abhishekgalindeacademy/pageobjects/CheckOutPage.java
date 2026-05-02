package abhishekgalindeacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import abhishekgalindeacademy.abstractcomponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// PageFactory

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement country;

	@FindBy(xpath = "//button[contains(@class,'ta-item')][2]")
	WebElement selectCountry;

	@FindBy(xpath = "//a[text()='Place Order ']")
	WebElement submitbutton;

	By results = By.xpath("//button[contains(@class,'ta-item')][2]");

	public void selectCountry(String CountryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country, CountryName).build().perform();
		waitfortheElementToAppear(results);
		selectCountry.click();

	}

	public ConfirmationPage sumbitOrder() {
		submitbutton.click();
		return new ConfirmationPage(driver);
	}

	

}
