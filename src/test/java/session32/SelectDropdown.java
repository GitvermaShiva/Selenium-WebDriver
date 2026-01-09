package session32;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropdown {
    public static void main(String[] args) throws InterruptedException {
        // Implementation for selecting dropdown options can be added here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://testautomationpractice.blogspot.com/");

        //Capturing the dropdown element
        WebElement dropdown = driver.findElement(By.xpath("//select[@id='country']"));
        Select country = new Select(dropdown);

        //Selecting an option from the dropdown using different methods
        country.selectByIndex(5);
        Thread.sleep(2000);
        country.selectByVisibleText("India");
        Thread.sleep(2000);
        country.selectByValue("uk");

        //Printing the options present in the dropdown
        List<WebElement> options = country.getOptions();
        for (WebElement option : options)
            System.out.println(option.getText());
    }
}
