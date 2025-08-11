package seleniumDay1;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


/*
 * 1) get methods
2) conditional methods
3) browser methods 
4) navigational methods
5) wait methods


get methods - we can access these methods through webdriver instance
----------
get(url) - opens the url on the browser
getTitle() - returns title of the page
getCurrentUrl() - retuns URL of the page
getPageSource()- returns source code of the page
getWindowHandle() - returns ID of the single Browser window
getWindowHandles() - retuns ID's of the multiple browser windows

conditional methods - access these commands thorugh WebElement
-----------------------
retuns boolean value( true/false)

isDisplayed() - we can check display status of the element
isEnabled() - we can check enable/disable status of the element/operational element
isSelected() - we can use to check the element is selected or not

browser methods
---------
close() - close single browser
quit() - close multiple browsers


Assignment
---------
https://testautomationpractice.blogspot.com/



 */
public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		
		//get(url) - opens the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		//getTitle() -- to get title of the page
		String title=driver.getTitle();
		System.out.println(title);
		
		//getCurrentUrl()-- to get URL of the page
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		//getPageSource() -- to get page source
		System.out.println(driver.getPageSource());
		
		//getWindowHandle()-- return window ID 		
		String windowId=driver.getWindowHandle();
		System.out.println("Window Id is : " +windowId ); //output Id will change for opening every single browser
		
		
		//Click on another link for opening new window
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> windowids=driver.getWindowHandles();
		System.out.println(windowids); //[2B93CBA3ABF880D5DA4914850123FB4E, 4C5467CBDFE879ADA1BFB232AEE274E1]
	}

}
