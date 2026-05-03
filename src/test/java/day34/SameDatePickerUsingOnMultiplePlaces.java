package day34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SameDatePickerUsingOnMultiplePlaces {
	
	//Selecting future date
	static void selectfuturedate(WebDriver driver, String year, String month, String date) 
	{
			//Select month & year
			while(true) 
			{
				String currentmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //will return the current month
				String currentyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();  //will return the current year
					
				if(currentmonth.equals(month) && currentyear.equals(year)) 
				{
					break;
				}
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();  //Next
				//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();  //Previous
			}
			
			//select the date
			List<WebElement>alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
				
			for(WebElement dt:alldates) 
			{
			  if(dt.getText().equals(date)) 
				{
					dt.click();
					break;
				}
			}
	}
	
	//Selecting past date
		static void selectpastdate(WebDriver driver, String year, String month, String date) 
		{
			//Select month & year
			while(true) 
			{
				String currentmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //will return the current month
				String currentyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();  //will return the current year
						
				if(currentmonth.equals(month) && currentyear.equals(year)) 
				{
					break;
				}
				//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();  //Next
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();  //Previous
				}
				
			//select the date
			List<WebElement>alldates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
					
			for(WebElement dt:alldates) 
			{
				if(dt.getText().equals(date)) 
				{
					dt.click();
					break;
				}
			}
		}


	public static void main(String[] args) 
	
	
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		// Method using send keys
		driver.switchTo().frame(0);
		
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("10/16/2025");
		
		//Method 2 : using date picker
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();  //Open date picker
		
		String year="2023";
		String month="June";
		String date="10";
		
		//selectfuturedate(driver, year, month, date);
		selectpastdate(driver, year, month, date);
			
			
			
		
		

	}

}
