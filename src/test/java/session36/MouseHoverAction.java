package session36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseHoverAction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.amazon.com/");

        WebElement e1 = driver.findElement(By.xpath("//span[normalize-space()='Account & Lists']"));
        WebElement e2 = driver.findElement(By.xpath("//span[normalize-space()='Account']"));

        Actions act = new Actions(driver);

        act.moveToElement(e1).moveToElement(e2).click().build().perform();

        Thread.sleep(5000);
        driver.quit();
    }
}
