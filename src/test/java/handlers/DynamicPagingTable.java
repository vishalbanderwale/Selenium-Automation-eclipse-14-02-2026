package handlers;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPagingTable {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        
        // total no of pages
        List<WebElement> totalPages = driver.findElements(By.xpath("//ul[@id='pagination']/li"));
        System.out.println("Total pages: " + totalPages.size());

        // clicking on each page
        for (int p = 1; p <= totalPages.size(); p++) {

            Thread.sleep(2000);

            // Click the page except first one
            if (p > 1) {
                driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='" + p + "']")).click();
                Thread.sleep(2000); // wait for table reload
            }

            System.out.println("\n=== Page: " + p + " ===");

            // Get rows again after page load (skip header using tbody)
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));
            List<WebElement> cols = driver.findElements(By.xpath("//table[@id='productTable']//tr/th"));

            // read data from the table
            for (int r = 1; r <= rows.size(); r++) {
                for (int c = 1; c <= cols.size(); c++) {

                    String cellText = driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr[" + r + "]/td[" + c + "]")).getText();
                    System.out.print(cellText + "\t");

                    // click checkbox at column 4
                    if (c == 4) {
                        driver.findElement(By.xpath("//table[@id='productTable']//tbody/tr[" + r + "]/td[4]/input")).click();
                    }
                }
                System.out.println();
            }
        }

        driver.quit();
    }
}
