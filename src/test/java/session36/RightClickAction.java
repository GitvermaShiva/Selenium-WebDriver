package session36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class RightClickAction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");

        WebElement e1 = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));

        Actions act = new Actions(driver);

        act.contextClick(e1).perform();

        driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();

        driver.switchTo().alert().accept();

        Thread.sleep(5000);
        driver.quit();
    }
}
