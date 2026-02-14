package hooks;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;
import utils.LoggerUtil;

public class Hooks {
	WebDriver driver;
	Logger log = LoggerUtil.getLogger(Hooks.class);
	
	@Before
	public void setup() {
		driver = DriverFactory.initDriver();
		driver.get("https://www.amazon.in");
		log.info("Launched Amazon");
	}
	
	@After
	public void tearDown() {
		driver.quit();
		log.info("Browser closed");
	}
}
