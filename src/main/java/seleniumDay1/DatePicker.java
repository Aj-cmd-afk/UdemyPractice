package seleniumDay1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePicker {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		//Switching in frame
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.className("demo-frame")));
		
		//Method1:: using sendkeys()
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='datepicker']"))).sendKeys("08/01/2025");
		
		
		//Method2: using date picker
		
		
		String year="2026";
		String month="July";
		String date= "10";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		//Select month & year
		
		while(true)
		{
			String CurrentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String CurrentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(CurrentMonth.equals(month)&& CurrentYear.equals(year) )
			{
				break;
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //tapping on the Next button
		}
		
		List<WebElement> AllDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt:AllDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		
		
	}

}
