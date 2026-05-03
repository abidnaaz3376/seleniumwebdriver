package day36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		
		//min_slider
		WebElement min_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		System.out.println("Default location before moving:"+min_slider.getLocation()); //(59, 250)
		
		act.dragAndDropBy(min_slider, 100, 250).perform();
		System.out.println("Default location after moving:"+min_slider.getLocation()); //(161, 246)
		
		
		//max_slider
		WebElement max_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		System.out.println("Default location before moving:"+max_slider.getLocation()); //(545, 282)
				
		act.dragAndDropBy(max_slider, -75, 250).perform();
		System.out.println("Default location after moving:"+max_slider.getLocation()); //(467, 278)
		
		
		

	}

}
