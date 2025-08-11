package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseRight_Click {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		WebElement click = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		Thread.sleep(3000);
		Actions rt = new Actions(driver);
		
		//Right click
		rt.contextClick(click).perform();
		
		WebElement copy = driver.findElement(By.xpath("//span[normalize-space()='Copy']"));
		//move to element and click
		rt.moveToElement(copy).click().perform();
		//close alert 
		driver.switchTo().alert().accept();
	}

}
