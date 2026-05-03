package day29;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthenticatedAlerts {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();

		//driver.get("https://the-internet.herokuapp.com/basic_auth");
		//driver.manage().window().maximize();
		
		//syntax
	//	driver.get("https:username:password@the-internet.herokuapp.com/basic_auth");
		
		//Implementation
		
		driver.get("https:admin:admin@the-internet.herokuapp.com/basic_auth");
		

	}

}
