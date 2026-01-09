package session35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Month;

import java.time.Duration;
import java.util.List;

public class DatePickerDemo2 {

    //Method for converting String object month to Month object month
    static Month convertMonth(String month) {
        return Month.valueOf(month.toUpperCase());
    }

    static void selectDate(WebDriver driver, String year, String month, String day) {
        //Selecting the required year from the year dropdown
        WebElement yearDropdown = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
        Select selectYear = new Select(yearDropdown);
        selectYear.selectByVisibleText(year);

        //Selecting the required month from the month dropdown
        WebElement monthDropdown = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
        Select selectMonth = new Select(monthDropdown);
        selectMonth.selectByVisibleText(month);

        //Capturing all the dates in a month
        List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//td/a"));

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

        driver.get("https://testautomationpractice.blogspot.com/");

        //Click on the date picker input field to open the calendar
        driver.findElement(By.xpath("//input[@id='txtDate']")).click();

        //Specify the past date to be selected
        String year="2025";
        String month="Dec";
        String day="20";

        selectDate(driver, year, month, day);

        //IF the month is not in the form of dropdown, use the below code to navigate to the required month
        //Comparing the displayed month and current month
//        while(true) {
//            //Capture the displayed month
//            String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
//
//            //Convert and compare the required month and current month
//            int compareMonths = convertMonth(month).compareTo(convertMonth(currentMonth));
//
//            if(compareMonths<0){
//                //Click on the previous button for the past date
//                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
//            } else if(compareMonths>0) {
//                //Click on the next button for the future date
//                driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
//            } else {
//                break;
//            }
//        }

        Thread.sleep(5000);
        driver.quit();
    }
}
