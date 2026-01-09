package session31;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandleAlerts {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Normal alert with ok button
        driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();

        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        // Confirmation alert with ok and cancel button
        driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();

        Thread.sleep(2000);
        driver.switchTo().alert().dismiss();

        // Prompt alert with input box, ok and cancel button
        driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();

        Thread.sleep(2000);
        Alert myalert = driver.switchTo().alert();
        myalert.sendKeys("Selenium Alert Handling");
        myalert.accept();
    }
}
