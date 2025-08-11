package seleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo {
	
	/*
	 * Xpath is an address of the element. 
	 * Xpath captured from the DOM{Document Object Modal}
	 * 2 types of xpath: 1. absolute xpath(full xpath), 2. Relative xpath(partial xpath)
	 * Which xpath is preferred : Relative Xpath is preferred
	 * Difference b/w Absoulte & Relative xpath ::
	 * a. Absolute xpath starts with / and Relative xpath starts with //
	 * b. Absoulte xpath do not use attributes and Relative xpath works with attributes. 
	 * c. Absolute xpath traverse through each node till finds element but Relative xpath directly jump and find element by using attribute. 
	 * Syntax Relative xpath with single attribute: //tagname[@attribute='value']
	 * Syntax Relative xpath with multiple attribute: //input[@name='search'][@placeholder='search']
	 * Xpath with and or operators: //input[@name='search' and @placeholder='search'] ; //input[@name='search'or @placeholder='search']
	 * Xpath with inner text - text() ::- //a[text()='Desktops']
	 *xpath with contains: //input[contains(@placeholder,'Sea')]  
	 *xpath with Starts-with() :: //input[starts-with(@placeholder,'Sea')]
	 *handling dynamic attributes:: //*[@id='start' or @id='stop']; //*[contains(@id,'st')]; //*[starts-with(@id, 'st')]
	 * 	 Chained Xpath:: //div[@id='logo']/a/img
	*/
	
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();

		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//Xpath with single attribute
			//driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("TShirts");
	
		//Xpath with multiple attributes
		 //driver.findElement(By.xpath("//input[@name='search'][@placeholder='Search']")).sendKeys("Tshirts");
		 
		//xpath with 'and'  'or'  operator
		
		//driver.findElement(By.xpath("//input[@name='search' and @placeholder='Search']")).sendKeys("Tshirts");
		//driver.findElement(By.xpath("//input[@name='search' or @placeholder='xyz']")).sendKeys("Tshirts");
		
		//xpath with text() - inner text
		
		//driver.findElement(By.xpath("//*[text()='MacBook']")).click();
		//https://demo.opencart.com/
		/*boolean displaystatus=driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
		System.out.println(displaystatus);
		
		String value=driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
		System.out.println(value);
		*/
		
		
			
			
		//xpath with contains()
		//Search
			
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("Tshirts");
		
		//xpath with start-with()
		//driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("Tshirts");
		
		
		
			//chianed xpath
		 boolean status=driver.findElement(By.xpath("//div[@id='logo']/a/img")).isDisplayed();
		System.out.println(status);
		
		
		
		
	}

}

