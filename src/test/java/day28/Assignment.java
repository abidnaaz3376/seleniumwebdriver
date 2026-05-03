package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Selenium");
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']/a"));
		
		System.out.println("Total number of links:"+links.size());
		
		List<String> linkTexts = new ArrayList<>();
		for (WebElement link: links) 
		{
			linkTexts.add(link.getText());
		}
		
		for(String text: linkTexts) 
		{
			driver.findElement(By.linkText(text)).click();
			System.out.println("Clicked on:"+ text);
		}
		

		// Get all window handles
        Set<String> windowIDs = driver.getWindowHandles();

        System.out.println("Total Windows Opened: " + windowIDs.size());

        // Print each window ID
        	for (String winID : windowIDs) {
            System.out.println("Window ID: " + winID);
          
            // Suppose you want to switch to the SECOND window
            String targetWindowID = windowIDs.toArray()[1].toString();

            // Switch to that window
            driver.switchTo().window(targetWindowID);
            System.out.println("Switched to window: " + driver.getTitle());
           
        }

       
        
	}

}
