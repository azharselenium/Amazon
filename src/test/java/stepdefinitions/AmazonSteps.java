package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.SearchResultsPage;
import utils.DriverFactory;

public class AmazonSteps {
	
	WebDriver driver = DriverFactory.driver;
	HomePage home = new HomePage(driver);
	SearchResultsPage sr = new SearchResultsPage(driver);
	
	@Given("user launches amazon website")
	public void user_launches_amazon_website() {
		//hooks
	}
	
	@When("user searches for {string}")
	public void user_searches_for(String item) throws Exception {
		home.searchProduct(item);
	}
	
	@Then("user validates iphone displayed and then clicks it")
	public void user_validates_iphone_displayed_and_then_clicks_it() {
		sr.validateiPhone();
		sr.clickiPhone();
	}
}
