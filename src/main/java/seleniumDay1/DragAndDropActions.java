package seleniumDay1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropActions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://webflow.com/made-in-webflow/dragdrop");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		Actions act = new Actions(driver);
		
		WebElement source = driver.findElement(By.xpath("//span[contains(text(),'Drag And Drop')]"));
		WebElement target = driver.findElement(By.xpath("//div[@class='wf-1rzwxxs --styled-fgreDe wf-1nioumf']"));
		
		
		act.dragAndDrop(source, target).perform();
		
		
		
	}

}
