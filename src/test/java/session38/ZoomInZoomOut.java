package session38;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ZoomInZoomOut {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        //driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://demo.nopcommerce.com/");

        Thread.sleep(3000);
        driver.manage().window().minimize();

        Thread.sleep(2000);
        driver.manage().window().maximize();

        JavascriptExecutor js=(JavascriptExecutor)driver;

        js.executeScript("document.body.style.zoom='50%'");  // set zoom level 50%

        Thread.sleep(3000);

        js.executeScript("document.body.style.zoom='80%'");  // set zoom level 80%

        Thread.sleep(5000);
    }
}
