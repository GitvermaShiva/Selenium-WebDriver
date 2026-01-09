package session23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LocatorDemo {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        //driver.get("https://www.google.com/");
        driver.get("https://www.selenium.dev/");
        driver.manage().window().maximize();

        //WebElement searchBox=driver.findElement(By.name("q")); //Locating a web element by 'name' locator
        //searchBox.sendKeys("MacBook"); //Passing value to the search box by action method 'sendKeys' of WebElement interface
        //driver.findElement(By.name("q")).sendKeys("MacBook"); //Single Step

        if(driver.findElement(By.id("Layer_1")).isDisplayed()) //'id' locator
            System.out.println("Logo displayed");
        else
            System.out.println("Logo not displayed");

        //driver.findElement(By.linkText("Register now!")).click(); //'linkText' locator (preferable)
        driver.findElement(By.partialLinkText("Reg")).click(); //'partialLinkText' locator

        //List<WebElement> headerLinks=driver.findElements(By.className("nav-link")); //'classname' locator (group of elements)
        System.out.println(driver.findElements(By.className("nav-link")).size());

        System.out.println(driver.findElements(By.tagName("a")).size()); //'tagName' locator (group of tags)
        System.out.println(driver.findElements(By.tagName("img")).size());
    }
}
