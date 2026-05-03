package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) 
	
	{
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Find total number of rows
		
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Total number of rows:"+rows);
		
		//Find total number of columns
		
		int col=driver.findElements(By.xpath("//table[@name='BookTable']//tr//th")).size();
		System.out.println("Total number of columns:"+col);
		
		//Read data from specific row and column (ex: 5th row and 1st col)
		
		String readdata=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
		System.out.println(readdata);
		
		//Read all the data from rows and columns
		/*for(int r=2; r<rows; r++) 
		{
			for(int c=1; c<col; c++) 
			{
				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
			}
			
			System.out.println();
		}*/
		
		//5) Print book names whose author is mukesh
		
		for(int r=2; r<rows; r++) 
		{
			String authorname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
			
			if(authorname.equals("Mukesh")) 
			{
				String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
				
				System.out.println(bookname+"\t"+authorname);
			}
		}
		
		//Find total price of the books
		
		int total=0;
		for(int r=2; r<=rows; r++) 
		{
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total=total+Integer.parseInt(price);
			
		
		}
		
		System.out.println("Total price of the books:"+total); //7100
		
		

		
	}

}
