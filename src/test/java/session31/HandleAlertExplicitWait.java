package session31;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandleAlertExplicitWait {
    public static void main(String[] args) throws InterruptedException {
        // Implementation using Explicit Wait for handling alerts
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Add explicit wait logic here to handle alerts
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();

        Thread.sleep(2000);
        Alert myAlert = wait.until(ExpectedConditions.alertIsPresent());
        myAlert.accept();
    }
}

