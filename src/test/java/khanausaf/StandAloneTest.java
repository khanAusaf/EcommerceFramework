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
import khanausaf.pageobject.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        String productname="ADIDAS ORIGINAL";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		LandingPage landingpage=new LandingPage(driver);
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("khan8084@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Samir@123");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("document.querySelector('.blinkingText').style.display='none';");

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		WebElement prod = products.stream().filter(
				product -> product.findElement(By.cssSelector(".container b")).getText().equals("ADIDAS ORIGINAL"))
				.findFirst().orElse(null);

		WebElement addtocart = prod.findElement(By.cssSelector(".card-body button:last-of-type"));

		addtocart.click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		WebElement cart= driver.findElement(By.cssSelector("button[routerlink*='cart']"));
		 wait.until(ExpectedConditions.elementToBeClickable(cart));
		 cart.click();
   
         List<WebElement> cartitems= driver.findElements(By.cssSelector(".cartSection h3"));
         Boolean selecteditem=cartitems.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productname));
         Assert.assertTrue(selecteditem);
         
         driver.findElement(By.cssSelector("div[class='subtotal cf ng-star-inserted'] button")).click();
         
         wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div[class='form-group']")));
         driver.findElement(By.cssSelector("div[class='form-group']" )).click();
         driver.findElement(By.cssSelector("input[placeholder='Select Country']" )).sendKeys("Ind");
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
         driver.findElement(By.xpath("//section[@class='ta-results list-group ng-star-inserted']/button[2]")).click();
         Thread.sleep(50000);
        // wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".list-group")));
         wait.until(ExpectedConditions.invisibilityOfElementLocated(
        	        By.cssSelector(".ngx-spinner-overlay")));
         wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".action__submit")));
        

         driver.findElement(By.cssSelector(".action__submit")).click();
         String confirm=driver.findElement(By.cssSelector(".hero-primary")).getText();
         Assert.assertTrue(confirm.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
         
        
           
            
             
	}
}
