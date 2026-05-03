package day37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) 
	
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//single file upload
		/*driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\BJS-050\\Downloads\\Sample Files\\sample1.txt");
		
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("sample1.txt"))
		{
			System.out.println("File uplaoded successfully");
		}
		else 
		{
			System.out.println("Failed upload");
		}*/
		
		//upload multiple files
		String file1="C:\\\\Users\\\\BJS-050\\\\Downloads\\\\Sample Files\\\\sample1.txt";
		String file2="C:\\\\Users\\\\BJS-050\\\\Downloads\\\\Sample Files\\\\sample2.txt";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		//validate - file name
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("sample1.txt") && (driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("sample2.txt")))
		{
			System.out.println("Text is matched");
		}
		else 
		{
			System.out.println("text is not matched");
		}
		
		//find total no upload file size-- validate file size
		int noofuploadedfile=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		if(noofuploadedfile==2) 
		{
			System.out.println("uploaded file size matched");
		}
		else 
		{
			System.out.println("incorrect file size, or unmatched file size");
		}

	}

}
