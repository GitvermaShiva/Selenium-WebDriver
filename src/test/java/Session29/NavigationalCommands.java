package Session29;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class NavigationalCommands {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

        //driver.get("https://www.orangehrm.com/");
        driver.navigate().to("https://www.orangehrm.com/");
        driver.navigate().to("https://demo.nopcommerce.com/");

        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().refresh();

        //driver.close();
    }
}

