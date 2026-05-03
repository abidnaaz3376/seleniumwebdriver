package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCountryDropDownWithSelect {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();

		//Click on country drop down
		//driver.findElement(By.xpath("//select[@id='country-list']")).click();
		
		//Select one option
		driver.findElement(By.xpath("//option[@value='2']")).click();
		
		//count total number of options
		List<WebElement>options =driver.findElements(By.xpath("//select[@id='country-list']//option"));
		
		System.out.println("Total number of options are:"+options.size());
		
		
		//Print all the options
		for(WebElement op:options) 
		{
			System.out.println(op.getText());
		}
		
		
		
		
		
	}

}
