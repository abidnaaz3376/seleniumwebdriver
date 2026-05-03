package day39;

import java.io.IOException;                   // for handling input/output exceptions
import java.net.HttpURLConnection;            // used to open and check HTTP connections
import java.net.URL;                          // used to represent and access URLs
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;                // Selenium locator
import org.openqa.selenium.WebDriver;         // Selenium WebDriver interface
import org.openqa.selenium.WebElement;        // represents HTML elements
import org.openqa.selenium.chrome.ChromeDriver; // Chrome browser driver

public class BrokenLinks {

    public static void main(String[] args) throws IOException {
        
        // 1️⃣ Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        
        // 2️⃣ Set implicit wait (waits up to 10 seconds for elements to appear)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // 3️⃣ Open the target website
        driver.get("http://www.deadlinkcity.com/");
        
        // 4️⃣ Maximize browser window
        driver.manage().window().maximize();

        // 5️⃣ Capture all links on the web page
        // <a> tags usually represent hyperlinks
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total number of links: " + links.size());

        // 6️⃣ Variable to count how many broken links we find
        int brokenLinks = 0;

        // 7️⃣ Loop through each <a> tag (each hyperlink)
        for (WebElement element : links) {
            
            // Get the URL (href attribute value)
            String url = element.getAttribute("href");

            // 8️⃣ Skip if href is empty or missing
            if (url == null || url.isEmpty()) {
                System.out.println("URL is empty or null, skipping...");
                continue; // go to the next link
            }

            try {
                // 9️⃣ Create a URL object from the href string
                URL link = new URL(url);
                
                // 🔟 Open a connection to that URL (server)
                HttpURLConnection conn = (HttpURLConnection) link.openConnection();
                
                // 11️⃣ Connect to the server
                conn.connect();

                // 12️⃣ Get the HTTP response code
                //    - 200 = OK (valid)
                //    - 404 = Not Found (broken)
                //    - 400+ = error responses
                if (conn.getResponseCode() >= 400) {
                    System.out.println(url + " ==> Broken link ❌");
                    brokenLinks++;
                } else {
                    System.out.println(url + " ==> Valid link ✅");
                }

                // 13️⃣ Close the connection
                conn.disconnect();

            } catch (Exception e) {
                // 14️⃣ Handle exceptions such as invalid URLs, timeouts, etc.
                System.out.println(url + " ==> Exception: " + e.getMessage());
                brokenLinks++;
            }
        }

        // 15️⃣ Print the total number of broken links found
        System.out.println("\nTotal broken links found: " + brokenLinks); //44

        // 16️⃣ Close the browser
        driver.quit();
    }
}
