package day35;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAssignment {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();

        Actions act = new Actions(driver);

        // Debit side - Bank
        WebElement bank = driver.findElement(By.xpath("//li[@id='credit2']/a"));
        WebElement bankTarget = driver.findElement(By.xpath("//ol[@id='bank']"));
        act.dragAndDrop(bank, bankTarget).perform();

        Thread.sleep(2000);

        // Debit side - Amount
        WebElement amount = driver.findElement(By.xpath("//li[@id='credit0']"));
        WebElement amountTarget = driver.findElement(By.xpath("//ol[@id='amt7']"));
        act.dragAndDrop(amount, amountTarget).perform();

        Thread.sleep(2000);
        
        //credit side -sales
        
        WebElement sales = driver.findElement(By.xpath("//a[normalize-space()='SALES']"));
        WebElement salestarget = driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));
        act.dragAndDrop(sales, salestarget).perform();
        
        Thread.sleep(2000);
        
        
        //credit side-amount
        WebElement salesamount = driver.findElement(By.xpath("//li[@id='fourth']/a")); 
        WebElement salesamounttarget = driver.findElement(By.xpath("//ol[@id='amt8']"));
        act.dragAndDrop(salesamount, salesamounttarget).perform();
        
        
        
    }
}
