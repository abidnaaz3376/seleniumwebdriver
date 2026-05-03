package day28;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException
	
	{
		// Navigational commands
		/*
		 * 1) navigate().to(url)
		 * 2) navigate().back()
		 * 3) navigate().forward()
		 * 4) navigate().refresh()
		 */
		
		WebDriver driver=new ChromeDriver();
		//driver.get("https://demo.nopcommerce.com/"); //get method accepts only string, while to can accept string or object url
		
		//driver.navigate().to("https://demo.nopcommerce.com/");
		
		//URL myurl=new URL("https://demo.nopcommerce.com/");
		//driver.navigate().to(myurl);
		
		driver.navigate().to("https://demo.nopcommerce.com/");
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();

	}

}
