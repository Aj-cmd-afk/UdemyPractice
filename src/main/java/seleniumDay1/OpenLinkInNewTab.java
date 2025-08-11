package seleniumDay1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTab {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement logIn = driver.findElement(By.xpath("//a[@class='ico-login']"));
		
		Actions act = new Actions(driver);
		act.keyDown(Keys.COMMAND).click(logIn).keyDown(Keys.COMMAND).perform();		//command + Login Link
		
		//Switching to login window
		
		List<String> id=new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(id.get(1)); //switching to page
		
		
		WebElement email = driver.findElement(By.xpath("//input[@id='Email']"));
		email.sendKeys("check@gmail.com");
		driver.switchTo().window(id.get(0));
		
		WebElement searchbox = driver.findElement(By.xpath("//input[@id='small-searchterms']"));
		searchbox.sendKeys("Hello");
		
	}

}
