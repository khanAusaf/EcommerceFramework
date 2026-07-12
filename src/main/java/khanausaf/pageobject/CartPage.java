package khanausaf.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartitems;

	// driver.findElement(By.cssSelector("div[class='subtotal cf ng-star-inserted']
	// button"));
	@FindBy(css = "div[class='subtotal cf ng-star-inserted'] button")
	WebElement checoutbutton;

	public boolean verifyDisplayProduct(String productname) {
		Boolean selecteditems = cartitems.stream().anyMatch(item -> item.getText().equalsIgnoreCase(productname));
		return selecteditems;
	}

	public CheckOutPage checkout() {
		checoutbutton.click();
		return new CheckOutPage(driver);
	}

}
