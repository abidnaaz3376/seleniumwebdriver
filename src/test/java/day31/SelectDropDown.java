package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) 
	
	{

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		Select drpcountry=new Select(drpCountryEle);
		
		//Select options from the drop down
		
		drpcountry.selectByVisibleText("Australia");
		//drpcountry.selectByValue("australia");
		//drpcountry.selectByIndex(5);
		
		//Capture the options from the drop down
		
		List<WebElement> options=drpcountry.getOptions();
		
		System.out.println("Number of options in country drop down:"+options.size());
		
		//Print all options from country drop dwon.
		/*for(int i=0; i<options.size(); i++) 
		{
			System.out.println(options.get(i).getText());
		}*/
		
		for(WebElement op:options) 
		{
			System.out.println(op.getText());
		}

	}

}
