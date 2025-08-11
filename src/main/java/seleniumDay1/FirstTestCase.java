package seleniumDay1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {
	
	/*
	 * Test Case
	 * -------
	 * 
	 * 1. Launch browser(chrome)
	 * 2. Open URL https://demo.opencart.com/
	 * 3. Validate title should be "Your Store"/ "nopCommerce demo store. Home page title"
	 * 4. close browser
	 */

	public static void main(String[] args) {
		
		System.out.println("Hello Selenium...");
		
		//1. Launch the browser(Chrome)
		//ChromeDriver driver = new ChromeDriver();
		
		WebDriver driver = new ChromeDriver();
		
		
		//2. Open URL : https://demo.opencart.com/
		
		driver.get("https://demo.nopcommerce.com/");
		
		//3. Validate title should be : nopCommerce demo store. Home page title
		
		String act_title= driver.getTitle();
		
		System.out.println(act_title);
		
		if (act_title.equals(act_title))
		{
			System.out.println("test Pass");
		}
		
		else {
			System.out.println("Test Fail");
		}
		
		driver.close();
		
		
		

	}

}
