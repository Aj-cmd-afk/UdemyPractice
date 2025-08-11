package seleniumDay1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocatorsDay2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		//driver.get("https://demo.nopcommerce.com/");
		driver.get("https://www.demoblaze.com/index.html");
		/*
		driver.manage().window().maximize();
		
		driver.findElement(By.id("small-searchterms")).sendKeys("Hello Check");
		
		WebElement Logo= driver.findElement(By.className("header-logo"));
		//boolean Status= Logo.isDisplayed();
		
		
		boolean Status=driver.findElement(By.className("header-logo")).isDisplayed();
		System.out.println("Display Status is: "+ Status);
		
		//Link text and partial Link Text --- only for Link
		
		driver.findElement(By.linkText("Electronics")).click();
		
		List<WebElement> HeaderLinks= driver.findElements(By.className("top-menu notmobile"));
		System.out.println("Size of Links: " + HeaderLinks.size());
		*/
		
		driver.manage().window().maximize();
		List<WebElement> Links=driver.findElements(By.tagName("a"));
		System.out.println(Links.size());
		List<WebElement> Img=driver.findElements(By.tagName("img"));
		System.out.println(Img.size());
		driver.findElement(By.linkText("Nexus 6")).click();
	}

}
