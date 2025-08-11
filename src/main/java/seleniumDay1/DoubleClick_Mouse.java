package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick_Mouse {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//Switch to Frame
		driver.switchTo().frame("iframeResult");
		
		WebElement t1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement t2 = driver.findElement(By.xpath("//input[@id='field2']"));
		
		WebElement copy = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		t1.clear();
		t1.sendKeys("Ajay");
		
		Actions ac = new Actions(driver);
		
		ac.doubleClick(copy).perform();
		
		String text1=  t1.getAttribute("value");
		System.out.println("text1 is: " + text1);
		
		if (text1.equals("Ajay"))
		{
			System.out.println("Both texts are equal");
		}
		else
		{
			System.out.println("Not equal");
		}
	}

}
