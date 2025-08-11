package seleniumDay1;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlebrowserWindows {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Thread.sleep(5000);
		
		Set<String> windowhandleids=driver.getWindowHandles();
		
		//Approach 1
		/*List<String> windowlist= new ArrayList(windowhandleids);
		String parentId=windowlist.get(0);
		String childId=windowlist.get(1);
		
		//Switch to another window
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		*/
		
		//Approch 2
		
		for(String winId : windowhandleids)
		{
			String title=driver.switchTo().window(winId).getTitle();
			System.out.println(title);
			
			if (title.equals("Human Resources Management Software | OrangeHRM HR Software"))
			{
				System.out.println(driver.getCurrentUrl());
				driver.close();
				
			}
		}
		
	}

}
