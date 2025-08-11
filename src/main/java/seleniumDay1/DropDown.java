package seleniumDay1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	/*
	 * 
--------
Dropdown box
-------------
1) select dropdown
2) Bootstrap dropdown
3) hidden drop down


select dropdown
-----------------

Select

selectByVisibleText()
selectByvalue()
selectByIndex()

<Select id="country">
 <option value="in">India<option>
 

getOptions() --- returns all the options from the dropdown as a WebElement.


Assignment
---------------
1) Handle country dropdown with/without  using Select class:
       https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/
			a) count total number of options
			b) print all the options 
		       c) select one option

2) Hidden dropdown
Login to OrangeHRM--> pim--> employee status


3) https://testautomationpractice.blogspot.com/
	colors multi select box

4) Google search box 
  - find number of options search
 - select one option.


	 */
	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement drpdown= driver.findElement(By.xpath("//select[@id='country']"));
		
		Select drp = new Select(drpdown);
		
		
		//1.select option from Dropdown by visible text
		//drp.selectByVisibleText("France");
		
		//2.select option by the value
		//drp.selectByValue("canada");
		
		//3.select by index
		drp.selectByIndex(3);
		
		//Capture number of options from dropdown
		List<WebElement> options = drp.getOptions();
		System.out.println(options.size());
		
		//printing the options
		for(int i = 0; i < options.size() ; i++)
		{
		System.out.println(	options.get(i).getText());
		}
		
		
		
		
		
		
		
		
		
		
	}

}
