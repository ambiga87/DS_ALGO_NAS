package utilities;

import org.openqa.selenium.WebDriver;
//import pages.homePage;
//import pages.registerPage;

public class baseTest {
	
	public WebDriver driver;
//	private homePage homepage;
//	private registerPage registerpage;
	
	 public WebDriver getDriver() {
		 if(driver == null) {
			 driver = DriverFactory.getDriver();
		 }
	        return driver;
	    }
	 
//	public homePage getHomepage() {
//		if(homepage == null) {
//			homepage = new homePage(getDriver());
//		}
//		return homepage;
//	}
//
//	public registerPage getRegisterpage() {
//		if(registerpage == null) {
//			registerpage = new registerPage(getDriver());
//		}
//		return registerpage;
//	}
}
