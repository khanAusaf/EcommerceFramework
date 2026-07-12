package khanausaf.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import khanausaf.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "div[class='form-group']")
	WebElement selectcountrytab;

	@FindBy(css = "input[placeholder='Select Country']")
	WebElement country;

	@FindBy(xpath = "//section[@class='ta-results list-group ng-star-inserted']/button[2]")
	WebElement selectcountry;

	@FindBy(css = ".action__submit")
	WebElement placeorder;
	
	@FindBy(css=".ngx-spinner-overlay")
	WebElement spinner;
	

	By listofcountry = By.cssSelector(".ta-results");

	public void SelectCountry() throws InterruptedException {
		selectcountrytab.click();
		country.sendKeys("Ind");
		waitForElementToAppear(listofcountry);
		selectcountry.click();
		Thread.sleep(50000);

	}

	public ConfirmationPage SubmitOrder() {
		waitForElementToDisappear(spinner);
		placeorder.click();
		return new ConfirmationPage(driver);
	}

}
