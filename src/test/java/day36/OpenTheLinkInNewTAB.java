package day36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenTheLinkInNewTAB {

	public static void main(String[] args) throws InterruptedException
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
		WebElement reg_link=driver.findElement(By.xpath("//a[normalize-space()='Register']"));
		
		//Press on control to open the register on the new tab
		act.keyDown(Keys.CONTROL).click(reg_link).keyUp(Keys.CONTROL).perform();
		
		List<String> ids=new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(ids.get(1));
		
		Thread.sleep(2000);
		//Enter something in first name
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Abid Naaz");
		
		driver.switchTo().window(ids.get(0));
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Tshirts");
		
		
		
		
		
		
		

	}

}
