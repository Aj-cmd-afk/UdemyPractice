package seleniumDay1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_staticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		List<WebElement> SizeRow= driver.findElements(By.xpath("//table[@class='table']//tbody//tr"));
		SizeRow.size();
		
		//table[@class='table']//tbody//tr[1]/td[6]
		double minPrice = Double.MAX_VALUE;
		int minRow = -1;
		
		
		for(int r =1; r<=SizeRow.size(); r++)
		{
			String PriceText = driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
			System.out.println("Row" + r + ": " +PriceText);
			
			
			double price = Double.parseDouble(PriceText.replace("$", "").trim());
			
			if (price < minPrice) {
                minPrice = price;
                minRow = r;
            }
        }

        System.out.println("Lowest price is $" + minPrice + " at row " + minRow);

        // Click the "Choose This Flight" button at the row with the lowest price
        driver.findElement(By.xpath("//table[@class='table']//tbody//tr[" + minRow + "]/td[1]/input")).click();

        
    }
}


