package session34;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DynamicPaginationTable {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("http://localhost/opencart/upload/admin/");
        driver.findElement(By.id("input-username")).sendKeys("admin");
        driver.findElement(By.id("input-password")).sendKeys("admin");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        //Close information dialog if present
        if(driver.findElement(By.xpath("//button[@class='btn-close']")).isDisplayed()){
            driver.findElement(By.xpath("//button[@class='btn-close']")).click();
        }

        driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click();
        driver.findElement(By.xpath("//ul[@id='collapse-6']//a[contains(text(),'Customers')]")).click();

        //Capturing page count
        String pageInfo=driver.findElement(By.xpath("//div[@class='col-sm-6 text-end']")).getText();
        System.out.println("Page Info: "+pageInfo);
//        String[] parts=pageInfo.split(" ");
//        int totalRecords=Integer.parseInt(parts[5]);
//        int recordsPerPage=Integer.parseInt(parts[3]);
//        int totalPages=(int)Math.ceil((double)totalRecords/recordsPerPage);
//        System.out.println("Total Pages: "+totalPages);

        int totalPages=Integer.parseInt(pageInfo.substring(pageInfo.indexOf("(")+1,pageInfo.indexOf(" Pages")));
        System.out.println("Total Pages: "+totalPages);

        //Repeating pages
        for(int p=1;p<=totalPages;p++)
        {
            //Navigating to page 'p'
            if(p>1)
            {
                WebElement active_page=driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
                active_page.click();
                Thread.sleep(3000);
            }

            //reading data from the page

            int noOfRows=driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr")).size();

            for(int r=1;r<=noOfRows;r++)
            {
                String customerName=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[2]")).getText();
                String email=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[3]")).getText();
                //String status=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]/td[5]")).getText();

                //System.out.println(customerName+"\t"+email+"\t"+status);
                System.out.println(customerName+"\t"+email);

            }

        }

        Thread.sleep(5000);
        driver.quit();
    }
}
