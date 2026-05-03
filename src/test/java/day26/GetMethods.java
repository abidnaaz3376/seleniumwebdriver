package day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException
	
	{
		//Here are following get methods available
		/* get(url)---->open the url in the browser
		 * get(title)---> return the title of the current page
		 * getcurrenturl()---> return the current url of the page
		 * getpagesource()----> return the source code of the page
		 * getwindowhandle()----> return the browser id of the focused window
		 * getwindowhandles()----> Return the browser IDS of the multiple open windows.
		 */
		
		WebDriver driver=new ChromeDriver();
		
		//get(url)---->open the url in the browser
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//get(title)---> return the title of the current page
		
		System.out.println(driver.getTitle()); //nopCommerce demo store. Home page title
		
		// getcurrenturl()---> return the current url of the page
		
		System.out.println(driver.getCurrentUrl()); //https://demo.nopcommerce.com/

		//getpagesource()----> return the source code of the page
		
		//System.out.println(driver.getPageSource());
		
		//getwindowhandle()----> return the browser id of the focused window
		
		/*String WindowId=driver.getWindowHandle();
		System.out.println("Window id is:"+WindowId);
		*/
		
		 //getwindowhandles()----> Return the browser IDS of the multiple open windows.
		
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		Thread.sleep(5000);

		Set<String> WindowIds=driver.getWindowHandles();
		System.out.println(WindowIds); //[7098D8880ACDD2502429F340B19675B2, 017A61675EDAC0D170854BE7EB3CF495]





	}

}
