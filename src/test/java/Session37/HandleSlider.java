package Session37;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HandleSlider {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        Actions act = new Actions(driver);

        WebElement min_slider = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
        Point start1 = min_slider.getLocation();
        System.out.println("Default Location of the min slider: " + start1); //(59, 247)
        act.dragAndDropBy(min_slider, 100, 0).perform();
        Point start2 = min_slider.getLocation();
        System.out.println("Location of the min slider after moving: " + start2); //(158, 247)

        WebElement max_slider = driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
        Point end1 = max_slider.getLocation();
        System.out.println("Default Location of the max slider: " + end1); //(510, 247)
        act.dragAndDropBy(max_slider, -100, 0).perform();
        Point end2 = max_slider.getLocation();
        System.out.println("Location of the max slider after moving: " + end2); //(411, 247)

        Thread.sleep(5000);
        driver.quit();
    }
}