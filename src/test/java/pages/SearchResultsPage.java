package pages;

import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.LoggerUtil;

public class SearchResultsPage {
	WebDriver driver;
	Logger log = LoggerUtil.getLogger(HomePage.class);
	boolean flag = false;
	WebElement ele=null;
	
	public SearchResultsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	public boolean validateiPhone() {
		log.info("Validating iphone");
		ele = driver.findElement(By.xpath("(//span[contains(text(),\"iPhone 17\")])[1]"));
		if(ele.isDisplayed()==true) {
			flag = true;
		}
		driver.findElement(By.xpath("(//span[contains(text(),\"iPhone 17\")])[1]")).click();
		return flag;
	}
	public void clickiPhone() {
		log.info("click on product");
		ele = driver.findElement(By.xpath("(//span[contains(text(),\"iPhone 17\")])[1]"));
		driver.findElement(By.xpath("(//span[contains(text(),\"iPhone 17\")])[1]")).click();
	}
	
}
