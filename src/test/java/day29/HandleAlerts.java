package day29;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException 
	
	{
		WebDriver driver=new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//Handle simple Alert
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Alert myalert=driver.switchTo().alert();
		System.out.println(myalert.getText());
	
		myalert.accept();
		*/
		
		//Handle Java script confirmation alert
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Alert myalert=driver.switchTo().alert();
		Thread.sleep(5000);
		
		System.out.println(myalert.getText());
		//myalert.accept();
		myalert.dismiss();
		*/
		
		//Handle java script prompt alert
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert myalert=driver.switchTo().alert();
		myalert.sendKeys("Welcome");
		Thread.sleep(5000);
		
		System.out.println(myalert.getText());
		//myalert.accept();
		myalert.dismiss();
		
	}

}
