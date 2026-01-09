package Session37;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class OpenLinkInNewTab {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.amazon.com/");

        WebElement link = driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));

        Actions act = new Actions(driver);

        // Open link in new tab
        act.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();

        // Switch to the new tab
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> handlesList = new ArrayList<>(windowHandles);

        driver.switchTo().window(handlesList.get(1));

        Thread.sleep(5000);
        driver.quit();
    }
}
