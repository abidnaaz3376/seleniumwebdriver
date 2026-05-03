package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement Action1=driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement Action2=driver.findElement(By.xpath("//div[@id='droppable']"));
		
		Actions act=new Actions(driver);
		Thread.sleep(5000);
		//drag and drop the source element into target element
		act.dragAndDrop(Action1, Action2).perform();
		
		WebElement dropedmsg=driver.findElement(By.xpath("//div[@id='droppable']//p"));
		String actualmsg=dropedmsg.getText();
		
		if(actualmsg.equals("Dropped!")) 
		{
			System.out.println("Drag and drop message is verified");
		}
		else 
		{
			System.out.println("Drag and drop message is not verified");
		}

	}

}
