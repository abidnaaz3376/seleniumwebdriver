package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//Test case1
/*1) Launch a chrome browser
 * 2) Open url https://demo.nopcommerce.com/
 * 3) Validate Title should be "nopCommerce demo store. Home page title"
 * 4) Close the browser
 */

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException 
	{
		
		//1) Launch a chrome browser
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		
		//2) Open url https://demo.opencart.com/
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		// 3) Validate Title should be "nopCommerce demo store. Home page title"
		
		String actual_title=driver.getTitle();
		
		if(actual_title.equals("nopCommerce demo store. Home page title")) 
		{
			System.out.println("Test passed");
		}
		else 
		{
			System.out.println("Test Failed");
		}
		
		
		//* 4) Close the browser
		
		driver.close();
		
	
		
		
	}

}
