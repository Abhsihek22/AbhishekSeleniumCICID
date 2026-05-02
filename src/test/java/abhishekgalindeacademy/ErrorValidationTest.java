package abhishekgalindeacademy;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import abhishekgalindeacademy.TestComponent.BaseTest;
import abhishekgalindeacademy.TestComponent.Retry;
import abhishekgalindeacademy.pageobjects.CartPage;
import abhishekgalindeacademy.pageobjects.ProductCatalogue;
public class ErrorValidationTest extends BaseTest {

	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)

	public void LoginErrorValidation() throws IOException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";

		landingPage.loginApplication("ArunShetty@gmail.com", "Welcome@123");

		//Assert.assertEquals("Incorrect email o password.", landingPage.getErrorMessage());
		Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage());
		
	}

	@Test
	public void ProductErrorValidation() {
		String productName = "ZARA COAT 3";
		ProductCatalogue productcatalogue = landingPage.loginApplication("ArunShetty@gmail.com", "Welcome@123");
		productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);
		CartPage cartpage = productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(false);
		
	}
}
