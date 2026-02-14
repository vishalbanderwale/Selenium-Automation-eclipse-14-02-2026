package webmethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		// Explict wait
		
		WebDriverWait myWait=new WebDriverWait(driver,Duration.ofSeconds(5)); // Declaration

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			driver.manage().window().maximize();
			
			// using Explicit wait
			
		WebElement x=myWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='http://www.orangehrm.com']")));
		
		x.click();
		
		driver.close();
		
		
			

	}

}
