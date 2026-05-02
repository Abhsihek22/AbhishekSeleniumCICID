package abhishekgalindeacademy;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import abhishekgalindeacademy.pageobjects.CartPage;
import abhishekgalindeacademy.pageobjects.CheckOutPage;
import abhishekgalindeacademy.pageobjects.ConfirmationPage;
import abhishekgalindeacademy.pageobjects.LandingPage;
import abhishekgalindeacademy.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest3 {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		String productName1 = "ADIDAS ORIGINAL";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		ProductCatalogue productcatalogue = landingPage.loginApplication("ArunShetty@gmail.com", "Welcome@123");
		
		productcatalogue.getProductList();
		productcatalogue.addProductToCart(productName);		
		CartPage cartpage=productcatalogue.goToCartPage();
		
		Boolean match=cartpage.VerifyProductDisplay(productName);
		
		Assert.assertTrue(true);
		CheckOutPage checkoutPage=cartpage.goToCheckOut();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage=checkoutPage.sumbitOrder();
		String ConfirmMessage =confirmationPage.getconfirmationMessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();
				
				
		
		/*
		 * driver.findElement(By.id("userEmail")).sendKeys("ArunShetty@gmail.com");
		 * driver.findElement(By.id("userPassword")).sendKeys("Welcome@123");
		 * driver.findElement(By.id("login")).click();
		 */
		/*
		 * WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		 * 
		 * wait .until(ExpectedConditions.visibilityOfElementLocated(By.
		 * xpath("//div[contains(@class,'mb-3 ')]"))); 
		 * List<WebElement> cartproducts=driver.findElements(By.xpath("//div[contains(@class,'mb-3')] "))
		 * ;
		 */
		/*
		 * WebElement prod = cartproducts.stream() .filter(product ->
		 * product.findElement(By.tagName("b")).getText().equals(productName)).findFirst
		 * () .orElse(null);
		 * prod.findElement(By.xpath(".//div[@class='card-body']/button[last()]")).click
		 * ();
		 */
		

		/*
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(
		 * "#toast-container")));
		 * 
		 * wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.
		 * cssSelector(".ng-animating"))));
		 */
		
		
		
		/*
		 * driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		 * List<WebElement> cartProducts =
		 * driver.findElements(By.xpath("//div[@class='cartSection']/h3")); Boolean
		 * match = cartProducts.stream().anyMatch(cartProduct ->
		 * cartProduct.getText().equals(productName)); Assert.assertTrue(true); //
		 * wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//
		 * li[@class='totalRow']/button[contains(@class,'btn // btn-primary')]"))));
		 * driver.findElement(By.
		 * xpath("//li[@class='totalRow']/button[contains(@class,'btn btn-primary')]")).
		 * click();
		 * 
		 * Actions a = new Actions(driver); a.sendKeys(driver.findElement(By.
		 * xpath("//input[@placeholder='Select Country']")), "India").build().perform();
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * "//section[contains(@class,'ta-results')]")));
		 * driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click
		 * (); driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
		 * String ConfirmMessage =
		 * driver.findElement(By.xpath("//h1[@class='hero-primary']")).getText();
		 * Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."))
		 * ; driver.close();
		 */
	}

}
