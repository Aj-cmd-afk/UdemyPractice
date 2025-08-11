package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_DatePicker {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		WebElement trname = driver.findElement(By.xpath("//input[@id='travname']"));
		trname.sendKeys("Ajay");
		
		
		WebElement trlname = driver.findElement(By.xpath("//input[@id='travlastname']"));
		trlname.sendKeys("Kumar");
		
		
		WebElement year=driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		year.click();
		
		
		
		WebElement gender = driver.findElement(By.xpath("//input[@id='sex_1']"));
		gender.click();
		
		
		
		
		
		
		

	}

}
