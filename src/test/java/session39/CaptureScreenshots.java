package session39;

import net.bytebuddy.pool.TypePool;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class CaptureScreenshots {

    static void takeFullScreenshot(TakesScreenshot TS, File filePath) {
            File source = TS.getScreenshotAs(OutputType.FILE);
            source.renameTo(filePath); // Moving the file to desired location
    }

    static void partialViewportScreenshot(WebElement pageArea, File filePath) {
            File source = pageArea.getScreenshotAs(OutputType.FILE);
            source.renameTo(filePath); // Moving the file to desired location
    }

    static void particularWebElementScreenshot(WebElement element, File filePath) {
            File source = element.getScreenshotAs(OutputType.FILE);
            source.renameTo(filePath); // Moving the file to desired location
    }

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://demo.nopcommerce.com");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10)); // Waiting for page load

        TakesScreenshot ts = (TakesScreenshot) driver;

        //1.) Full page screenshot
        File targetfile1 = new File(System.getProperty("user.dir")+"\\screenshots\\nopcommerce_fullpage.png");

        takeFullScreenshot(ts, targetfile1);

        //2.) Partial viewport screenshot
        WebElement pageAreaSection = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@class='product-grid home-page-product-grid']")));
        File targetfile2 = new File(System.getProperty("user.dir")+"\\screenshots\\nopcommerce_viewport.png");

        partialViewportScreenshot(pageAreaSection, targetfile2);

        //3.) Particular webelement screenshot
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='small-searchterms']")));
        File targetfile3 = new File(System.getProperty("user.dir")+"\\screenshots\\nopcommerce_searchbox_element.png");

        particularWebElementScreenshot(searchBox, targetfile3);

        Thread.sleep(5000);
        driver.quit();
    }
}
