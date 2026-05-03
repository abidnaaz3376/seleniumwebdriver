package day39;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleSVGElement {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        // 1️⃣ Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.tagName("button")).click();

        // 2️⃣ Wait for dashboard to load
        Thread.sleep(3000);

        // 3️⃣ Click the "Time" SVG icon in sidebar
        driver.findElement(By.xpath("//span[normalize-space()='Time']/ancestor::a//*[name()='svg']")).click();

        // 4️⃣ Optional - verify page title or URL
        System.out.println("Navigated to: " + driver.getCurrentUrl());

        driver.quit();
    }
}
