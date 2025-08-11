package seleniumDay1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class handleAlerts {
	
	/*
	 * Alerts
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
	 */

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1. Normal alert with OK button
		
		/*driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click(); //open alert box
		
		Thread.sleep(5000);
		
		//switch to alert window/popup
		Alert myalert=driver.switchTo().alert();
		myalert.accept(); //for OK on the pop up
		
		//driver.switchTo().alert().accept();s
		//driver.switchTo().alert().dismiss();
		
		myalert.dismiss(); //for CANCEL on the 
		
		*/
		
		
		//2. Confirmation alert - OK & Cancel 
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();
		WebElement confirm = driver.findElement(By.xpath("//p[@id='result']"));
		System.out.println(confirm.getText());
		String Ctext = confirm.getText();
		
		if (Ctext.equals("You clicked: Ok"))
		{
			System.out.println("Validated Confirm text Sucessfully");
		}
		*/
		
		//3. Prompt alert - Input box
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert alert=driver.switchTo().alert();
		
		System.out.println("text msg on alert:" + alert.getText());
		alert.sendKeys("Hello Alert");
		alert.accept();
		
		
		
		
		
	}

}
