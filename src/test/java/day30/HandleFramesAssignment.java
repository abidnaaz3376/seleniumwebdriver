package day30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFramesAssignment {

	public static void main(String[] args) 
	
	{
		//Test case assignment
		/*
		 * 1) https://ui.vision/demo/webtest/frames/
		 * 2) go to 5th frame
		 * 3) click on link and open a new iframe
		 * 4) switch to inner iframe
		 * 5) check logo presence in inte inner i frame
		 * 
		 */
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		WebElement frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.linkText("https://a9t9.com")).click();
		
		driver.switchTo().frame(driver.findElement(By.linkText("https://a9t9.com")));
		
		WebElement logo=driver.findElement(By.xpath("//img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']"));
		boolean status=logo.isDisplayed();
		
		System.out.println("logo status is:"+status);
		
		
	}

}
