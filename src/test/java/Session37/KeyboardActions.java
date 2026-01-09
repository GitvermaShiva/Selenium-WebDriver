package Session37;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class KeyboardActions {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://text-compare.com/");
        Actions act = new Actions(driver);

        driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("My name is Shivam Verma.");

        act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform(); // Select All

        act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform(); // Copy

        act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform(); // Switch to second textarea

        act.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform(); // Paste

        Thread.sleep(5000);
        driver.quit();
    }
}
