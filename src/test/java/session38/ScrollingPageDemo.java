package session38;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ScrollingPageDemo {
    public static void main(String[] args) throws InterruptedException {
        // Implementation for scrolling page demo goes here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.amazon.com");

        JavascriptExecutor js =(JavascriptExecutor) driver;

        //1) Scroll down by pixel number
        //js.executeScript("window.scrollBy(0,1000)","");
        //System.out.println("Y axis value after scrolling down: "+js.executeScript("return window.pageYOffset;"));

        //2) Scroll down until an element is visible
        //WebElement makeUpRemover=driver.findElement(By.xpath("//img[@alt='Neutrogena Makeup Remover Wipes Micellar Alcohol-Free Face Towelettes Remove Waterproof Mascara & Oil, Compostable 100%...']"));
        //js.executeScript("arguments[0].scrollIntoView();", makeUpRemover);
        //System.out.println("Y axis value after scrolling down: "+js.executeScript("return window.pageYOffset;"));

        //3) Scroll down to the end of the page
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println("Y axis value after scrolling to the end: "+js.executeScript("return window.pageYOffset;"));

        //Scroll back to the top of the page
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");

        Thread.sleep(5000);
        driver.quit();
    }
}
