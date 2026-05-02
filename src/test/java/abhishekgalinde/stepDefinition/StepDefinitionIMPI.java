package abhishekgalinde.stepDefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import abhishekgalindeacademy.TestComponent.BaseTest;
import abhishekgalindeacademy.pageobjects.CartPage;
import abhishekgalindeacademy.pageobjects.CheckOutPage;
import abhishekgalindeacademy.pageobjects.ConfirmationPage;
import abhishekgalindeacademy.pageobjects.LandingPage;
import abhishekgalindeacademy.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionIMPI extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productcatalogue;
	public ConfirmationPage confirmationPage;
	

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		//code
		landingPage=launchApplication();
		
		
	}
	
	@Given("Login with username {string} and password {string}")
	public void Login_with_username_and_password(String username , String Password)
	{
		 productcatalogue = landingPage.loginApplication(username, Password);
	}
	
	@When("I add product {string} from Cart")
	public void I_add_product_from_Cart(String productName)
	{
		List<WebElement>products=productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);
	}
	

	
	@And("Checkout {string} and submit the order")
	public void Checkout_productName_and_submite_the_order(String productName)
	{
		CartPage cartpage = productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartpage.goToCheckOut();
		checkoutPage.selectCountry("India");
		confirmationPage = checkoutPage.sumbitOrder();
	}
	
	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmationPage(String string)
	{
		String ConfirmMessage = confirmationPage.getconfirmationMessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase(string));
		driver.close();

	}
	
	 @Then ("{string} message is displayed")
	 public void message_is_displayed(String string1)
	 {
		 
		 Assert.assertEquals(string1,landingPage.getErrorMessage());
		 driver.close();
	 }
			 
	
}
