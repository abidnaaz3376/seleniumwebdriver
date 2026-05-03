package day29;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentSelectPaginationTableCheckboxes {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// Get all pagination buttons (1,2,3,4)
		List<WebElement> pages=driver.findElements(By.xpath("//div[@id='pagination']//a"));
		
		// Create a list to store all checkbox elements or values
		List<WebElement> allCheckboxes = new ArrayList<>();
		for(int i=0; i<pages.size(); i++) 
		{
			 // Re-locate pagination buttons each time because DOM refreshes after click
			pages=driver.findElements(By.xpath("//div[@id='pagination']//a"));
			pages.get(i).click();
		}
		
		// Wait for table to load (you can use WebDriverWait here)
	    Thread.sleep(5000);
	    
	    // Collect checkboxes on this page
	    List<WebElement> checkboxes = driver.findElements(By.xpath("//table[@id='productTable']//input[@type='checkbox']"));
	    
	    // You can either store them or perform actions
	    for (WebElement cb : checkboxes)
	    {
	    	cb.click();
	    }
	        
	 // Optional: print how many checkboxes were found
	    System.out.println("Total checkboxes found: " + allCheckboxes.size());
		
	}

}
