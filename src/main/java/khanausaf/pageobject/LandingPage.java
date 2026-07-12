package khanausaf.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import khanausaf.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;

		// initElements menthod intilize @findby driver
		PageFactory.initElements(driver, this);

	}

	// WebElement UserEmail=driver.findElement(By.id("userEmail"));
	// page factory design
	@FindBy(id = "userEmail")
	WebElement UserEmail;

	@FindBy(id = "userPassword")
	WebElement userpassword;

	@FindBy(id = "login")
	WebElement login;

	public ProductCatalogue login(String email, String password) {
		UserEmail.sendKeys(email);
		userpassword.sendKeys(password);
		login.click();
		return new ProductCatalogue(driver);
	

	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}
}
