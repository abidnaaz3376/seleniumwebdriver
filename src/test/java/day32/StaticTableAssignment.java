package day32;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableAssignment {

	public static void main(String[] args) throws InterruptedException 
	
	
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		//choose your departure city
		
		driver.findElement(By.xpath("//select[@name='fromPort']//option[@value='Boston']")).click();
		
		//choose your destination city
		driver.findElement(By.xpath("//select[@name='toPort']//option[@value='London']")).click();
		
		Thread.sleep(3000);
		
		//Click on find flights button
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		//Find the lowest price from the list and click on the choose this flight button
		
		// Step 1: Capture all price elements
		
		List<WebElement> priceElements = driver.findElements(By.xpath("//table[@class='table']/tbody/tr/td[last()]"));
		
		 // Step 2: Create a map to store (price → rowIndex)
        Map<Double, Integer> priceMap = new HashMap<>();

        for (int i = 0; i < priceElements.size(); i++) {
            String priceText = priceElements.get(i).getText().replace("$", "").trim();
            double priceValue = Double.parseDouble(priceText);
            priceMap.put(priceValue, i + 1); // +1 because XPath rows start at 1
        }

        // Step 3: Sort prices in ascending order
        List<Double> sortedPrices = new ArrayList<>(priceMap.keySet());
        Collections.sort(sortedPrices);

        // Step 4: Get the lowest price and its row number
        double lowestPrice = sortedPrices.get(0);
        int lowestPriceRow = priceMap.get(lowestPrice);

        System.out.println("Lowest Price: $" + lowestPrice);
        System.out.println("Lowest Price is in row: " + lowestPriceRow);

        // Step 5: Click on the "Choose This Flight" button in the same row
        WebElement chooseButton = driver.findElement(
                By.xpath("//table[@class='table']/tbody/tr[" + lowestPriceRow + "]/td[1]/input")
        );
        chooseButton.click();

        //Entering the valyes in the from
        
        driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Abid Naaz");
        driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Nasserabad Lahore");
        driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Lahore");
        driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Pakistan");
        driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("12345"); 
        driver.findElement(By.xpath("//select[@id='cardType']//option[2]")).click();
        driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("1234567890");
        driver.findElement(By.xpath("//input[@id='creditCardMonth']")).sendKeys("October");
        driver.findElement(By.xpath("//input[@id='creditCardYear']")).sendKeys("2025");
        driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("Abid Naaz");
        driver.findElement(By.xpath("//input[@id='rememberMe']")).click();
        
        Thread.sleep(5000);
        
        //After submitting form click on purchase flight
        
        driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
        
        //Validate message "Thank you for your purchase today!"
        
        String title=driver.findElement(By.xpath("//h1[normalize-space()='Thank you for your purchase today!']")).getText();
        
        if(title.equals("Thank you for your purchase today!")) 
        {
        	System.out.println("Test Passed");
        }
        else 
        {
        	System.out.println("Test Failed");
        }
        
        
        
        
        
    

	}

  }

