package day33;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestAutomationDynamicTableAssignment {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // Find total pages
        List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']//li"));
        int total_pages = pages.size();
        System.out.println("Total pages: " + total_pages);

        // Loop through each page
        for (int p = 1; p <= total_pages; p++) 
        {
            
            // Click each page link
            if (p > 1) 
            {
                WebElement pageLink = driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='" + p + "']"));
                pageLink.click();
                Thread.sleep(1000); // wait for table to load
            }

            // Read all rows from current page
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));
            for (WebElement row : rows) {
                String id = row.findElement(By.xpath("./td[1]")).getText();
                String name = row.findElement(By.xpath("./td[2]")).getText();
                String price = row.findElement(By.xpath("./td[3]")).getText();
                System.out.println(id + " | " + name + " | " + price);

                // Select checkbox
                WebElement checkbox = row.findElement(By.xpath("./td[4]/input"));
                checkbox.click();
            }

            System.out.println("---- End of Page " + p + " ----");
        }

        driver.quit();
    }
}
