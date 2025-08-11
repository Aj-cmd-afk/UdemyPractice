package seleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		WebElement txt1 = driver.findElement(By.xpath("(//textarea[@id='inputText1'])[1]"));
		WebElement txt2 = driver.findElement(By.xpath("((//textarea[@id='inputText2'])[1]"));
		
		
		txt1.sendKeys("Hello");
		
		Actions act = new Actions(driver);
		
		//Cmd + A -select the text
		
		
		act.keyDown(Keys.COMMAND).sendKeys("A").keyUp(Keys.COMMAND).perform();
		
		
		
		//Cmd + C - Copy the text
		
		act.keyDown(Keys.COMMAND).sendKeys("C").keyUp(Keys.COMMAND).perform();

		
		
		//TAB - move to next tab
		
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		
		//Cmd+ V - paste 
		act.keyDown(Keys.COMMAND).sendKeys("V").keyUp(Keys.COMMAND).perform();
		act.keyDown(Keys.COMMAND).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.COMMAND).perform();
		
	}

}
