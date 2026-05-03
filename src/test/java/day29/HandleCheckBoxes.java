package day29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) 
	
	{
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Select single check box
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//Select All check boxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		//Approach 1
		/*for(int i=0;i<checkboxes.size();i++) 
		{
			checkboxes.get(i).click();
		}*/
		
		//Approach 2
		/*for(WebElement checkbox:checkboxes) 
		{
			checkbox.click();
		}
		*/
		//select last three check boxes
		/*for(int i=4; i<checkboxes.size();i++) 
		{
			checkboxes.get(i).click();
		}*/
		
		//select first three check boxes
		for(int i=0; i<3; i++) 
		{
			checkboxes.get(i).click();
		}
		
		//Unselect checkboxes if they are already selected
		
		/*for(int i=0; i<checkboxes.size();i++) 
		{
			if(checkboxes.get(i).isSelected()) 
			{
				checkboxes.get(i).click();
			}
		}*/
		
		

	}

}
