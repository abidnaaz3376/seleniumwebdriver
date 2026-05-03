package day26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) 
	
	{
		// Following are these conditional methods
		/* access there commands through web element, always return true/false
		 * 1) IsDisplayed()----> check the displayed status 
		 * 2) IsEnabled()---> check the status is field or button enabled or not
		 * 3) Is selected, check the checkbox, radio button is selected or not
		 * 
		 */
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		driver.manage().window().maximize();
		
		// 1) IsDisplayed()----> check the displayed status 
		
		/*WebElement status=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("logo status displayed:"+status.isDisplayed()); //logo status displayed:true
	    */
		
		System.out.println(driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed()); //true
		
		// IsEnabled()---> check the status is field or button enabled or not
		
		//WebElement status=driver.findElement(By.xpath("//input[@id='FirstName']"));
		//System.out.println("Field is enabled:"+status.isEnabled());
		
		//Is selected, check the checkbox, radio button is selected or not
		
		System.out.println("Before selecting the gender........");
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-male']")).isSelected()); //false
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-female']")).isSelected()); //false
		
		//After selecting the male radio button
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		
		System.out.println("Before selecting the male gender........");
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-male']")).isSelected()); //true
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-female']")).isSelected()); //false

		//After selecting the fe_male radio button
		driver.findElement(By.xpath("//input[@id='gender-female']")).click();
				
		System.out.println("Before selecting the female gender........");
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-male']")).isSelected()); //false
		System.out.println(driver.findElement(By.xpath("//input[@id='gender-female']")).isSelected()); //true

		
		

	}

}
