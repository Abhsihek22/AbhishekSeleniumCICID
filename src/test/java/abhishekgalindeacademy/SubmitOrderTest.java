package abhishekgalindeacademy;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import abhishekgalindeacademy.TestComponent.BaseTest;
import abhishekgalindeacademy.pageobjects.CartPage;
import abhishekgalindeacademy.pageobjects.CheckOutPage;
import abhishekgalindeacademy.pageobjects.ConfirmationPage;
import abhishekgalindeacademy.pageobjects.OrderPage;
import abhishekgalindeacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})

	
	
	public void sumbitOrder(HashMap<String,String> input) throws IOException {
		// TODO Auto-generated method stub

		
		ProductCatalogue productcatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement>products=productcatalogue.getProductList();
		productcatalogue.addProductToCart(input.get("product"));
		CartPage cartpage = productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkoutPage = cartpage.goToCheckOut();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.sumbitOrder();
		String ConfirmMessage = confirmationPage.getconfirmationMessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods= {"sumbitOrder"})
	public void OrderHistoryTest() {
		
		//"ZARA COAT 3";
		
		ProductCatalogue productcatalogue = landingPage.loginApplication("ArunShetty@gmail.com", "Welcome@123");
		OrderPage orderpage=productcatalogue.goToOrderPage();
		Assert.assertTrue(orderpage.VerifyOrderDisplay(productName));

	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String, String>>data= getjsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}


	//ScreenShots
	public String getScreenShot(String testCaseName) throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+ "\\reports\\"+testCaseName+ ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+ "\\reports\\"+testCaseName+ ".png";
	}
	
	
	/*
	 * @DataProvider public Object[][] getData() { return new Object [][]
	 * {{"ArunShetty@gmail.com","Welcome@123","ZARA COAT 3"},{"AnkitaN@gmail.com",
	 * "Welcome@12345","ADIDAS ORIGINAL"}}; }
	 */
	
	
	
	/*
	 * HashMap<String,String> map=new HashMap<String,String> (); map.put("email",
	 * "ArunShetty@gmail.com"); map.put("password", "Welcome@123");
	 * map.put("product", "ZARA COAT 3");
	 * 
	 * 
	 * HashMap<String,String> map1=new HashMap<String,String> (); map1.put("email",
	 * "AnkitaN@gmail.com"); map1.put("password", "Welcome@12345");
	 * map1.put("product", "ADIDAS ORIGINAL");
	 */
	
	
	
}
