package day33;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMTable {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

        Thread.sleep(3000);

        // Click on Admin menu
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        Thread.sleep(3000);

        // Read all rows
        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@role='row']"));
        System.out.println("Total rows found: " + rows.size());

      

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.xpath("./div[@role='cell']"));
            
            String username = cells.get(1).getText();
            String userRole = cells.get(2).getText();
            String employeeName = cells.get(3).getText();
            String status = cells.get(4).getText();

            System.out.println(username + " | " + userRole + " | " + employeeName + " | " + status);

          
        
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
