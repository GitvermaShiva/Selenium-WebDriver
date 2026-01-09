// java
package Session29;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ClosingSpecificBrowserWindow {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            String parentHandle = driver.getWindowHandle();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"))).click();

            for (String handle : driver.getWindowHandles()) {
                if (handle.equals(parentHandle)) continue;
                driver.switchTo().window(handle);
                String title = driver.getTitle();
                System.out.println(title);
                if (title != null && title.contains("OrangeHRM")) {
                    driver.close();
                }
            }
            driver.switchTo().window(parentHandle);
        } finally {
            driver.quit();
        }
    }
}
