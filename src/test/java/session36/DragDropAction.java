package session36;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragDropAction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //Drag and Drop action example
        driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");

        //switch to frame
        driver.switchTo().frame("iframeResult");

        WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
        box1.clear(); // clears box1
        box1.sendKeys("WELCOME");

        WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
        WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

        Actions act = new Actions(driver);
        act.doubleClick(button).perform();

        //validation : box2 should contains "WELCOME"
        String text = box2.getAttribute("value");
        System.out.println("captured value is: " + text);

        if (text.equals("WELCOME")) {
            System.out.println("Text copied..");
        } else {
            System.out.println("Text Not copied properly..");
        }

        Thread.sleep(5000);
        driver.quit();
    }
}