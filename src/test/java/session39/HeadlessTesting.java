package session39;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class HeadlessTesting {
    public static void main(String[] args) throws InterruptedException {
        // Headless testing code would go here
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new"); // Enable headless mode

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://demo.nopcommerce.com");
        Thread.sleep(5000); // Wait for 5 seconds to let the page load

        System.out.println("Title of the page: " + driver.getTitle());
    }
}
