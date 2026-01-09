package session38;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JavaScriptExecutorDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.amazon.com");

        //driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("MacBook Pro");
        //driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();

        WebElement searchbox=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        WebElement searchButton=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));

        // Use JavaScript to set value in search box
        //((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value='MacBook Pro';", searchbox);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        //Passing value to search box without using sendKeys() method
        js.executeScript("arguments[0].setAttribute('value','MacBook Pro')", searchbox);

        //Clicking on search button using JavaScript
        js.executeScript("arguments[0].click()", searchButton);

        Thread.sleep(5000);
        driver.quit();
    }
}
