package session27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
    public static void main(String[] args){

        WebDriver driver=new ChromeDriver();

        driver.get("https://www.orangehrm.com/");

        //isDisplayed() method
        WebElement element=driver.findElement(By.xpath("//img[@src='/public/_resources/themes/orangehrm/dist/images/OrangeHRM_Logo.svg']"));
        System.out.println("Display Status: "+element.isDisplayed());

        //isEnabled() method
        WebElement element2=driver.findElement(By.xpath("//input[@id='Form_submitForm_EmailHomePage']"));
        System.out.println("Enable Status: "+element2.isEnabled());

        //isSelected() method
        driver.get("https://demo.nopcommerce.com/register");
        driver.findElement(By.xpath("//input[@id='gender-male']")).click();
        WebElement element3=driver.findElement(By.xpath("//input[@id='gender-male']"));
        System.out.println("Select Status: "+element3.isSelected());
    }
}
