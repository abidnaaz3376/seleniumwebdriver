package day36;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args)
	
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		
		//driver.switchTo().newWindow(WindowType.TAB);  //opens the tab in same browser
		driver.switchTo().newWindow(WindowType.WINDOW);  //opens the window in new browser
		driver.get("https://www.orangehrm.com/");

	}

}
