package session24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocator {

    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();

        //driver.get("https://demo.nopcommerce.com");
        //driver.get("https://website-preprod.uat-paytm.bank.in/");
        driver.get(" https://www.flipkart.com/");
        driver.manage().window().maximize(); //Maximize the browser window (Chaining of methods)

        //driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirts");
        //driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirts"); //Tag name is optional but separators('#', '.')
        //driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-Shirts");
        //driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("T-Shirts");
        //driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("T-Shirts");
        //id attribute is not available for this element

        driver.findElement(By.cssSelector("input[placeholder='Search for Products, Brands and More']")).sendKeys("T-Shirts");
    }

}
