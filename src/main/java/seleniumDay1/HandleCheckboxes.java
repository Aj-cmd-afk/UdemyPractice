package seleniumDay1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. How to select single Checkbox
		
		WebElement Checkbox1 = driver.findElement(By.xpath("//input[@id='sunday']"));
		System.out.println("Checking if it is selected?" + Checkbox1.isSelected() );
		//Checkbox1.click();
		System.out.println("Checking if it is selected?" + Checkbox1.isSelected());
		
		//2. How many checkbox are there?
		
		List<WebElement> OnlyCheckBox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println(OnlyCheckBox.size());
		
		//3. Want to select all checkboxes
		
		//for(int i = 0; i <OnlyCheckBox.size(); i++)
		//{
		//	OnlyCheckBox.get(i).click();
		//}
		
		//4. want to select last 3 checkboxes
		//total number of checkboxes - how many checkboxes do you want to select = starting index
		//for (int i = OnlyCheckBox.size()-3;i<OnlyCheckBox.size() ; i++ )
		//{
		//	OnlyCheckBox.get(i).click();
		//}
		
		//5. want to select first 3 checkboxes
		
		for (int i=0; i<2 ; i++)
		{
			OnlyCheckBox.get(i).click();
		}
		
		//6. select / unselect checkboxes
		for(int i = 0; i < OnlyCheckBox.size(); i ++)
			
		{
			if (OnlyCheckBox.get(i).isSelected())
			{
				OnlyCheckBox.get(i).click();
			}
			else
			{
				OnlyCheckBox.get(i).click();
			}
		}
			
		
		
		
	}

}
