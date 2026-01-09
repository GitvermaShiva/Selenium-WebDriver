package Session29;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HandleBrowserWindows {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();

        Set<String> windowIDs=driver.getWindowHandles();
        //Cannot extract individual items from a Set collection, no get method

        //Approach1 for accessing the window IDs
        List<String> windowList=new ArrayList<>(windowIDs); //Converting to List collection
        String parentID=windowList.get(0);
        String chileID=windowList.get(1);

        //Approach2 if we have so many windows
        for(String windId:windowIDs){
            String title=driver.switchTo().window(windId).getTitle();

            if(title.equals("OrangeHRM")){
                System.out.println(driver.getCurrentUrl());
                //Some validation on the parent window
            }
        }

        //Still the driver is on parent window
        System.out.println("Page title:"+driver.getTitle());

        //Swithing to child window
        driver.switchTo().window(chileID);
        System.out.println("Page title:"+driver.getTitle());

        //Switching to parent window
        driver.switchTo().window(parentID);
        System.out.println("Page title:"+driver.getTitle());
    }
}
