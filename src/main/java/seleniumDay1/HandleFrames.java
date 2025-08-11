package seleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {
	
	/*
	 * Day-30
-------
Alerts
-------

accept()

driver.switchTo().alert().accept()   // close alert box using ok button
driver.switchTo().alert().dismiss()  // close alert box using cancel button
driver.switchTo().alert().getText() // capture text value from alert
driver.switchTo().alert().sendKeys()  // pass the text into inputbox inside the alert

how to capture alert box without using switcho().alert() ?
Ans: using explicit wait


frames
---------
driver.switchTo().frame(name)
driver.switchTo().frame(id)
driver.switchTo().frame(WebElement)
driver.switchTo().frame(index)

driver.switchTo().defaultContent();
inner frame/nested frame



Assingments
----------
1) click on login then handle alert : https://mypage.rediff.com/login/dologin

2) https://ui.vision/demo/webtest/frames/
1) switch to  5th frame
2) click on link  - opens new iframe
3) switch to inner frame 
4)  check logo presence in the inner frame.
	 */

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		
		Thread.sleep(5000);
		
		WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		
		
		 driver.switchTo().frame(frame1);
		 driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("hello");
		 driver.switchTo().defaultContent();
		 
		 WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		 driver.switchTo().frame(frame2);
		 
		 driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Automation");
		 driver.switchTo().defaultContent();
		 
		 //frame 3
		 WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		 driver.switchTo().frame(frame3);
		 //switch to inner frame(part of frame 3)
		 driver.switchTo().frame(0);
		 driver.findElement(By.xpath("//span[normalize-space()='I am a human']")).click();
		 
		
	}

}
