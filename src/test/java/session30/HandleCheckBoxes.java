package session30;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleCheckBoxes {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://testautomationpractice.blogspot.com/");

        //Select the checkboxes
        //driver.findElement(By.xpath("//input[@id='sunday']")).click();

        //Capturing all the checkboxes
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        System.out.println("Number of checkboxes:" + checkboxes.size());

        //Selecting all the checkboxes by looping statement
//        for(int i=0; i<checkboxes.size(); i++){
//            checkboxes.get(i).click();
//        }
        //Another easy approach using for-each loop
//        for(WebElement checkbox: checkboxes){
//            checkbox.click();
//        }

        //Selecting last-three checkboxes
//        for(int i=4; i<checkboxes.size(); i++){
//            checkboxes.get(i).click();
//        }

        //Selecting first-three checkboxes
        for(int i=0; i<3; i++){
            checkboxes.get(i).click();
        }

        Thread.sleep(3000);
        //Unselecting selected and selecting unselected checkboxes
        for (WebElement checkbox : checkboxes) {
            if(checkbox.isSelected())
                checkbox.click(); //Unselect
             else
                checkbox.click(); //Select
        }

            //Selecting checkboxes randomly
        for(int i=0; i<checkboxes.size(); i++) {
            if (i == 1 || i == 3 || i == 5)
                checkboxes.get(i).click();
        }
    }
}
