package session25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathLocator {
    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();

        driver.get("https://flipkart.com");
        driver.manage().window().maximize();

        //XPath with single attribute
        //driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).sendKeys("MacBook");

        //XPath with single attribute
        //driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More'][@name='q']")).sendKeys("MacBook");

        //XPath with 'AND' & 'OR' Operators
        //driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More' and @name='q']")).sendKeys("MacBook");
        //driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More' or @name='q']")).sendKeys("MacBook");

        //XPath for inner-text using 'text()' method
        //driver.findElement(By.xpath("//span[text()='Login']")).click();

        //XPath with 'contains()' method and 'starts-with()' methods
        //driver.findElement(By.xpath("//*[contains(@alt,'Minutes')]")).click();
        driver.findElement(By.xpath("//img[starts-with(@alt,'Minu')]")).click();

        //Chained XPath; Combination of abs and rel xpaths (Parent element to child element)
        driver.findElement(By.xpath("//div[@class='Mgtgpz']/div/img[@alt='Minutes']")).click();
    }
}
