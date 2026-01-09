package session35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickerDemo1 {

    static void selectFutureDate(WebDriver driver, String year, String month, String day) {
        while(true) {
            //Capture the displayed month and year
            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

            //Compare the captured month and year with the required month and year
            if(currentMonth.equals(month) && currentYear.equals(year)) {
                break;
            } else {
                //Click on the next button for the future date
                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
            }
        }

        //Capturing all the dates in a month
        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr/td/a"));

        //Iterate through the dates and compare with the required date
        for(WebElement date : allDates) {
            if(date.getText().equals(day)) {
                date.click();
                break;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://jqueryui.com/datepicker/");

        //Switch to the frame containing the date picker
        WebElement calendar_frame = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
        driver.switchTo().frame(calendar_frame);

        //Click on the date picker input field to open the calendar
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();

        //Specify the future date to be selected
        String year="2027";
        String month="October";
        String day="15";

        //Call the method to select the future date
        selectFutureDate(driver, year, month, day);

        Thread.sleep(5000);
        driver.quit();
    }
}
