package seleniumDay1;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement search= driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(search)).sendKeys("testing");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//a")));
		
		
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//a"));
		Thread.sleep(4000);
		
		System.out.println("Number of Links:" + links.size());
		
		
		for (WebElement SeachLinks:links)
		{
			System.out.println(SeachLinks.getText());
			SeachLinks.click();
		}
		
		Set<String> windowhandle=driver.getWindowHandles();
		
		for(String winhand:windowhandle)
			
		{
			String title= driver.switchTo().window(winhand).getTitle();
			System.out.println(title);
		}
	}

}
