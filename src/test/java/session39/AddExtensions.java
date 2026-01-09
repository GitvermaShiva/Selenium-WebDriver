package session39;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

public class AddExtensions {
    public static void main(String[] args) throws InterruptedException {
        // Headless testing code would go here
        ChromeOptions options = new ChromeOptions();
        File file = new File("D:\\SeleniumWebDriver\\src\\test\\java\\session39\\extensions\\SelectorsHub-CRX-File.crx");
        options.addExtensions( file);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://demo.nopcommerce.com");
        Thread.sleep(5000); // Wait for 5 seconds to let the page load

        System.out.println("Title of the page: " + driver.getTitle());
    }
}
