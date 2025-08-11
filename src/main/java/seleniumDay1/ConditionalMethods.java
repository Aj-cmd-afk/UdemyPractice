package seleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
	
	/*
	 * conditional methods - access these commands thorugh WebElement
-----------------------
retuns boolean value( true/false)

isDisplayed() - we can check display status of the element
isEnabled() - we can check enable/disable status of the element/operational element
isSelected() - we can use to check the element is selected or not





	 */

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed
		//WebElement Logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		//System.out.println("Display Status of Logo: " + Logo.isDisplayed());
		
		boolean Logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
		System.out.println("Logo status if displayed: " +Logo );
		
		
		//isEnabled()
		boolean enableStatus=driver.findElement(By.id("FirstName")).isEnabled();
		System.out.println("First name enabbble status: " + enableStatus);
		
		
		//isSelected() --before selection 
		WebElement male_radio=driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female_radio=driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("before selection male radio: " + male_radio.isSelected());
		System.out.println("before Selection female radio: " + female_radio.isSelected());
		
		
		//isSelected() -- after selection
		male_radio.click();
		female_radio.click();
		System.out.println("After selection male radio: " + male_radio.isSelected());
		System.out.println("before Selection female radio: " + female_radio.isSelected());
		
		
		boolean newsletter=driver.findElement(By.xpath("//input[@id='Newsletter']")).isEnabled();
		System.out.println(newsletter);
		
		
		
		
	}

}
