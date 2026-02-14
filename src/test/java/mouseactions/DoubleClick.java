package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				driver.manage().window().maximize();
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				WebElement field1=	driver.findElement(By.xpath("//input[@id='field1']"));		

			//	WebElement field2=	driver.findElement(By.xpath("//input[@id='field2']"));	
				
				WebElement btn=	driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
				
				Thread.sleep(5000);
				
			field1.clear();
			
			Thread.sleep(5000);
			
			field1.sendKeys("vishal singh");
			
			Actions ac=new Actions(driver);
			
			
			
			ac.doubleClick(btn).perform();
			
			// validation both i/p must have same text
			
			if(field1.getAttribute("value").equals("vishal singh")) {
			
				System.out.println("test case passed");
				
			}else {
				System.out.println("test case failed");
			}
			
			
			
			

	}

}
