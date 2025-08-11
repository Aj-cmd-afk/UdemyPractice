package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SleepCommand {
	
	/*
	 * wait methods
------------

Synchronization

NoSuchElementException - Element is not present on the page. Synchronization.
ElementNotFoundException - Locator is in-correct



Thread.sleep(time in ms)
--------
Adv:
----
1) easy to use

DisAdv
-------------
1) if the time is not suffitient then you will get exception
2) it will wait for maximum time out. this will reduce the performace script.
3) multiple times




implicit wait
-----------
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

Adv:
1) single time/one statement
2) it will not wait till maximum time if the element is availble
3) Applicable for all the elements
4) easy to use

Disadvantge:
1) if the time is not suffitient then you will get exception
	 */

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //implicit wait
		
		//Thread.sleep(5000); 
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("ajay");
		

	}

}
