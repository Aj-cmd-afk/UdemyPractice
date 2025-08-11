package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class handleAlertByUsingExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		
		
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click(); //open alert box
		
		Thread.sleep(5000);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		Alert myalert=wait.until(ExpectedConditions.alertIsPresent());
		
		myalert.accept();
		
	}

}
