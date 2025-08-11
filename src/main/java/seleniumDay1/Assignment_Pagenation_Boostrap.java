package seleniumDay1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_Pagenation_Boostrap {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/recruitment/viewCandidates");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[normalize-space()='Admin']")).click();
		
		//div[@class='oxd-table-body']//div[@role='row']/div[2]
		
		List<WebElement> totalrwcl = driver.findElements(By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border']"));
		totalrwcl.size();
		
		
		
		
		
		// Loop through and get the 2nd cell (username) from each row
		for (int i = 0; i < totalrwcl.size(); i++) {
		    WebElement usernameCell = totalrwcl.get(i).findElement(By.xpath("./div[2]"));
		    System.out.println("Row " + (i+1) + ": " + usernameCell.getText());
		}
		
	}

}
