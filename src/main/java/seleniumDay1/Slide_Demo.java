package seleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slide_Demo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		WebElement min_slider = driver.findElement(By.xpath("//span[1]"));
		min_slider.getLocation();
		
		System.out.println("Location of min Slider " + min_slider.getLocation());  //59, 250 (x,y)
		
		
		Actions act=new Actions(driver);
		
		act.dragAndDropBy(min_slider, 50, 195).perform();
		
		System.out.println("Location after Drag" + min_slider.getLocation());
		
		WebElement max_slider = driver.findElement(By.xpath("//span[2]"));
		System.out.println("Location of Max Slider " + max_slider.getLocation()); //721,250
		
		act.dragAndDropBy(max_slider, -100, 250).perform(); 
		
		System.out.println("Location of Max Slider after moving" + max_slider.getLocation()); 

		
	}

}
