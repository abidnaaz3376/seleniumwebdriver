package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowids=driver.getWindowHandles();
		
		//Approach 1
		
		/*List<String> WindowList=new ArrayList(windowids);
		String parentID=WindowList.get(0);
		String ChildID=WindowList.get(1);
		
		//Switch to Child Window
		driver.switchTo().window(ChildID);
		System.out.println(driver.getTitle());
		
		//Switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
		
		//Approach 2
		
		for(String Windid:windowids) 
		{
			String title=driver.switchTo().window(Windid).getTitle();
			
			if(title.equals("OrangeHRM")) 
			{
				System.out.println(driver.getCurrentUrl());
				
			}
			
			
			
		}
		

	}

}
