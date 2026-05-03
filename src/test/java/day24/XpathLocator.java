package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathLocator {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//xpath with single attribute
		
		//driver.findElement(By.xpath("//input[@placeholder='Search store']")).sendKeys("T-shirts");
		
		//xpath with multiple  attribute
		
		//driver.findElement(By.xpath("//input[@placeholder='Search store'][@type='text']")).sendKeys("T-shirts");
		
		//Xpath with and or operator
		//driver.findElement(By.xpath("//input[@placeholder='Search store' and @type='text']")).sendKeys("T-shirts");
		//driver.findElement(By.xpath("//input[@placeholder='Search store' or @type='text']")).sendKeys("T-shirts");
		//driver.findElement(By.xpath("//input[@placeholder='Search store' or @type='xyz']")).sendKeys("T-shirts");
		
		//Xpath with inner text- text();
		//driver.findElement(By.xpath("//a[text()='Books']")).click();
		
		//Xpath with contains method
		//driver.findElement(By.xpath("//input[contains(@placeholder, 'Sea')]")).sendKeys("T-shirts");
		
		//Xpath with starts with method
		//driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Sea')]")).sendKeys("T-shirts");
		
		//Chained Xpath with method
		driver.findElement(By.xpath("//div[@class='search-box store-search-box']/form/input")).sendKeys("T-shirts");
		

	}

}
