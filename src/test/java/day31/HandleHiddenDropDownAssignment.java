package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleHiddenDropDownAssignment {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//Login steps
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		//click on PIM
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		
		//Click on job title drop down
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")).click();
		

		//select single option
		//driver.findElement(By.xpath("//span[normalize-space()='Full-Time Permanent']")).click();
		//Thread.sleep(5000);

		
		//count number of options
		List<WebElement>options=driver.findElements(By.xpath("//div[@role='listbox']//span"));
		//Thread.sleep(5000);

		System.out.println("Number of options are:"+options.size());
		
		for(WebElement op:options) 
		{
			System.out.println(op.getText());
		}

	}

}
