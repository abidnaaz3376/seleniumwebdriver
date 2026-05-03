package day25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAxesDemo {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://money.rediff.com/gainers/bse/daily/groupa");
		driver.manage().window().maximize();
		
		//Self - selects the current node
		String text=driver.findElement(By.xpath("//a[contains(text(),'Coforge')]/self::a")).getText();
		System.out.println("Self:"+text);
		
		//parent- select the parent of the current node (always one)
		 text=driver.findElement(By.xpath("//a[contains(text(),'Coforge')]/parent::td")).getText();
		 System.out.println("parent:"+text);
		 
		


	}

}
