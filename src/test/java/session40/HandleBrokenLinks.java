package session40;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class HandleBrokenLinks {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("http://www.deadlinkcity.com/");

        // Capture all the links from the website
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total number of links: " + links.size());

        int brokenLinkCount = 0;

        for (WebElement linkElement : links) {
            String hrefValue = linkElement.getAttribute("href");

            if (hrefValue == null || hrefValue.isEmpty()) {
                System.out.println("Not possible to check ");
                continue; // skip to the next link
            }

            try {
                URL linkURL = new URL(hrefValue); // converted href value from string to URL format
                HttpURLConnection connection = (HttpURLConnection) linkURL.openConnection(); // open connection to the server
                if(connection.getResponseCode() >= 400) {
                    System.out.println(hrefValue + " ====> Broken link");
                    brokenLinkCount++;
                } else {
                    System.out.println(hrefValue + " ====> Valid link");
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
