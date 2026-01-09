package session22;

/*
    Test case
    ---------
    1.) Launch browser
    2.) Open URL https://demo.opencart.com/
    3.) Validate title should be "Your Store"
    4.) Close browser
*/

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FirstTestCase {
    public static void main(String[] args){
        //1.) Launching browser (chrome)
        //ChromeDriver driver=new ChromeDriver();
        WebDriver driver=new EdgeDriver();

        //2.) Opening URL https://demo.opencart.com/
        //driver.get("https://demo.opencart.com/");
        driver.get("https://www.google.com/");

        //3.) Validating the "title" should be "Google"
        String actual_title= driver.getTitle();
        if(actual_title.equals("Google"))
            System.out.println("Test Passed");
        else
            System.out.println("Test Failed");

        //4.) Closing the browser
        //driver.close();
        driver.quit();
    }
}
