package seleniumDay1;

import java.time.Duration;
import java.util.List;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SuggestionDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		
		List <WebElement> listdrp= driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		
		System.out.println(listdrp.size());
		
		for(int i=0;i<listdrp.size();i++)
		{
		System.out.println(listdrp.get(i).getText());
		
		if(listdrp.get(i).getText().equals("selenium"))
		{
			listdrp.get(i).click();
			break;
		}
	}

}
}