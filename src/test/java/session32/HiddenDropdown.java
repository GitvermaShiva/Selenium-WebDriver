package session32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HiddenDropdown {
    public static void main(String[] args) throws InterruptedException {
        // Implementation for handling hidden dropdowns can be added here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //Login steps
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        //Clicking in PIM module
        driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();

        //Select single element from hidden dropdown
        driver.findElement(By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[1]")).click();
        //driver.findElement(By.xpath("//span[normalize-space()='Automaton Tester']")).click();

        Thread.sleep(5000);
        //Counting total options in hidden dropdown
        List<WebElement> options = driver.findElements(By.xpath("//div[@role='option']//span"));
        System.out.println("Total options in dropdown: " + options.size());

        Thread.sleep(5000);
        driver.quit();
    }
}
