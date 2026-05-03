package day33;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDynamicTables {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		driver.get("http://localhost/opencart/admin/");
		driver.manage().window().maximize();

		// Enter username
		WebElement username = driver.findElement(By.xpath("//input[@id='input-username']"));
		username.clear();
		username.sendKeys("admin");
		 
		// Enter password
		WebElement password = driver.findElement(By.xpath("//input[@id='input-password']"));
		password.clear();
		password.sendKeys("admin");
		Thread.sleep(5000);
		 
		// Click on login button
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		//Click on close button if available
		
		if(driver.findElement(By.xpath("//button[@class='btn-close']")).isDisplayed()) 
		{
			driver.findElement(By.xpath("//button[@class='btn-close']")).click();
		}
		
		//Click on customer dropdown
		
		driver.findElement(By.xpath("//i[@class='fas fa-user']")).click();
		
		//click on customers in drop down
		
		driver.findElement(By.xpath("//ul[@id='collapse-6']//a[contains(text(),'Customers')]")).click();
		 
	}
}
