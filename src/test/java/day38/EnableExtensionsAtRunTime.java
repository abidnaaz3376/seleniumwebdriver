package day38;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRunTime {

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        File file = new File("C:\\Users\\BJS-050\\Downloads\\CRX FILES\\selectorshub.crx");

        if (!file.exists()) {
            System.out.println("Extension file not found!");
            return;
        }

        options.addExtensions(file);
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://text-compare.com/");

        System.out.println("Extension loaded successfully!");
    }
}
