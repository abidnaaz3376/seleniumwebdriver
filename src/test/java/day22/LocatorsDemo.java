package day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args)
	
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
		List<WebElement> LinkText = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links:"+LinkText.size());
		
		List<WebElement> totalimages=driver.findElements(By.tagName("img"));
		System.out.println("Total number of images:"+totalimages.size());

		//driver.findElement(By.linkText("Phones")).click();
	
		driver.findElement(By.partialLinkText("Lap")).click();
	}

}
