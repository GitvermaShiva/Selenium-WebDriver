package session31;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatingAlert {
    public static void main(String[] args) {
        // Implementation for handling authenticating alerts can be added here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //driver.get("https://the-internet.herokuapp.com/basic_auth");

        // Note: For basic authentication alerts, the username and password
        // can be passed in the URL as follows:
        //driver.get("https://USERNAME:PASSWAORD@_URL");
        driver.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
    }
}
