package utilities;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static WebDriver getDriver() {
		if (driver.get() == null) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--start-maximized");
		    driver.set(new ChromeDriver(options));
		    // Disable save password popup
//            Map<String, Object> prefs = new HashMap<>();
//            prefs.put("credentials_enable_service", false);
//            prefs.put("profile.password_manager_enabled", false);
//            options.setExperimentalOption("prefs", prefs);
//
//            options.addArguments("--disable-save-password-bubble");
//            options.addArguments("--disable-infobars");
//            options.addArguments("--disable-extensions");
//            options.addArguments("--disable-notifications");
//            options.addArguments("--remote-allow-origins=*");
//            options.addArguments("--start-maximized");
//
//            // Unique Chrome user data dir each run
//            String userProfile = System.getProperty("user.dir") + "/tempProfile" + System.currentTimeMillis();
//            options.addArguments("user-data-dir=" + userProfile);
		    Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("profile.default_content_setting_values.notifications", 2);
	        prefs.put("autofill.profile_enabled", false);
	        prefs.put("autofill.credit_card_enabled", false);
	        options.setExperimentalOption("prefs", prefs);

	        // Chrome flags
	        options.addArguments("--disable-save-password-bubble");
	        options.addArguments("--disable-features=AutofillServerCommunication,AutofillEnableAccountWalletStorage");
	        options.addArguments("--disable-extensions");
	        options.addArguments("--disable-popup-blocking");
	        options.addArguments("--disable-notifications");
	        options.addArguments("--no-first-run");
	        options.addArguments("--no-default-browser-check");
	        options.addArguments("--start-maximized");
	        options.addArguments("--remote-allow-origins=*");

	        // 🔥 Key part — create a unique, fresh Chrome user-data-dir each run
	        String userProfile = System.getProperty("java.io.tmpdir") + "/tempProfile_" + System.currentTimeMillis();
	        options.addArguments("user-data-dir=" + userProfile);

            driver.set(new ChromeDriver(options));
		}
		return driver.get();
	}
	
	public static void quitDriver() {
		WebDriver webdriver = driver.get();
		if (webdriver != null) {
			webdriver.quit();
			driver.remove();
		}
	}
}

