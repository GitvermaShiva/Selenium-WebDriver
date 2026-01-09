package session33;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {
    public static void main(String[] args) throws InterruptedException {
        // Implementation for static table handling can be added here
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        //Finding nimber of rows and columns in the static table
        int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        int cols = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();

        System.out.println("Rows: " + rows);
        System.out.println("Columns: " + cols);

        //Capturing specific cell data
        String cellData = driver.findElement(By.xpath("//table[@name='BookTable']//tr[4]/td[2]")).getText();
        System.out.println("Data at row 4, column 2: " + cellData);

        //Reading all the data from the table
        for (int r = 2; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();
                System.out.print(data + "\t");
            }
            System.out.println();
        }

        Thread.sleep(5000);
        driver.quit();
    }
}
