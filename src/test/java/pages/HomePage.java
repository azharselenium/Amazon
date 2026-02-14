package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import hooks.Hooks;
import utils.LoggerUtil;

public class HomePage {
	WebDriver driver;
	Logger log = LoggerUtil.getLogger(HomePage.class);
	
	By searchBox = By.id("twotabsearchtextbox");
	By searchBtn = By.id("nav-search-submit-button");
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void searchProduct(String product) throws Exception{
		log.info("Searching for the product "+product);
		Thread.sleep(10000);
		driver.findElement(searchBox).sendKeys(product);
		driver.findElement(searchBtn).click();		
	}
}
