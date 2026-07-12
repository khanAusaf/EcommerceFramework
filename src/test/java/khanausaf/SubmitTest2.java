package khanausaf;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import khanausaf.pageobject.CartPage;
import khanausaf.pageobject.CheckOutPage;
import khanausaf.pageobject.ConfirmationPage;
import khanausaf.pageobject.LandingPage;
import khanausaf.pageobject.ProductCatalogue;

public class SubmitTest2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String productname = "ADIDAS ORIGINAL";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		LandingPage landingpage = new LandingPage(driver);
		landingpage.goTo();
		ProductCatalogue productcatalogue = landingpage.login("khan8084@gmail.com", "Samir@123");

		List<WebElement> products = productcatalogue.getProductList();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.querySelector('.blinkingText').style.display='none';");

		productcatalogue.addProductTocart(productname);

		CartPage cartpage = productcatalogue.goToCart();
		Boolean selecteditem = cartpage.verifyDisplayProduct(productname);
		Assert.assertTrue(selecteditem);

		

		CheckOutPage checkoutpage=cartpage.checkout();
		checkoutpage.SelectCountry();
		ConfirmationPage confirmmessage = checkoutpage.SubmitOrder();
		String confirms = confirmmessage.getconfirmation();

		

		Assert.assertTrue(confirms.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

	}
}
