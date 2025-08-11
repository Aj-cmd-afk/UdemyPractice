package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_Alert_iframe {

	public static void main(String[] args) throws InterruptedException {
		
		//alert
		
		/*WebDriver driver = new ChromeDriver();
		driver.get("https://mypage.rediff.com/login/dologin");
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		*/
		
		
		//Iframe
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		WebElement frame5 = driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.manage().window().maximize();
		
		driver.switchTo().frame(frame5);
		
		driver.findElement(By.xpath("//a[@href='https://a9t9.com']")).click();
		
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='logo']"))).click();
		
		
		WebElement logo = driver.findElement(By.xpath("//a[@id='logo']"));
		
		if (logo.isDisplayed())
		{
			System.out.println("logo validated sucess");
		}
		else
		{
			System.out.println("logo not validated ");
		}
		
		
	}

}
