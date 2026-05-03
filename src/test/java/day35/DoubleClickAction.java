package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		//Switch to frame
		driver.switchTo().frame("iframeResult");
		
	
		
		//Capture all fields xpath

		//div[@id='iframecontainer']
		//input[@id='field1']
		//input[@id='field2']
		//button[normalize-space()='Copy Text']
		
		WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		//Clear the field 1
		box1.clear();
		
		//Pass the text "WELCOME"
		
		box1.sendKeys("WELCOME");
		
		//Double click on the button
		
		Actions act=new Actions(driver);
		
		act.doubleClick(button).perform();
		
		//Validation box2 should contain "WELCOME"
		
		String text=box2.getAttribute("value");
		System.out.println("Text captured value is:"+text);
		
		if(text.equals("WELCOME")) 
		{
			System.out.println("Text copied");
		}
		else 
		{
			System.out.println("Text not copied");
		}
		

	}

}
