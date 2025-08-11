package seleniumDay1;

import java.net.URL;
import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationCommand {
	
	/*
	 * Navigational commands----
	 * navigate().to(url)
	 * navigate().back()
	 * navigate().forward()
	 * navigate().refresh()
	 * 
	 * driver.get() -- only accepts URL in string format
	 * driver.navigate().to()---accepts URL in string format && object format as well
	 * 
	 * getWindowhandle()
	 * getWindowhandles()
	 * 
	 */

	public static void main(String[] args) throws MalformedURLException {
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/"); //accept URL only in string format
		
		//driver.navigate().to("https://demo.nopcommerce.com/"); //navigate.to accept URL object
		
		URL myurl = new URL("https://demo.nopcommerce.com/");
		
		driver.navigate().to(myurl);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();

	}

}
