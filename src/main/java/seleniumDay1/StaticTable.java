package seleniumDay1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait( Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. total number of Rows
		List<WebElement> tr = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
		
		System.out.println(tr.size());
		
		//2. total number of columns
		
		List<WebElement> cl = driver.findElements(By.xpath("//table[@name='BookTable']//tr//th"));
		System.out.println(cl.size());
		
		//3. read data from specific rows and column
		String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(data);
		
		//4. Read all rows and column
		/*for(int r=2 ; r <tr.size() ;r++)
			
			for(int c=1; c< cl.size(); c++)
			{
				String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
	*/
		//5. want to print BookName if the Author name is Mukesh
		for (int r = 2 ; r <tr.size(); r++)
		{
			String arname = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			System.out.println(arname);
			
			if(arname.equals("Mukesh"))
			{
				String BookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				System.out.println("BookName when Auther name is Mukesh: " + BookName+ "\t"+ arname);
			}
			
		}
		
		//6. Printing all Price and adding it
		int total =0;
		for (int r = 2; r < tr.size(); r++)
		{
			String priceNumber = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total = total + Integer.parseInt(priceNumber);
			
			
		}
		System.out.println(total);
	}

}
