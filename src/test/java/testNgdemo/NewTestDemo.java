package testNgdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

/*
 1)open application
 2)test logo presence
 3)login 
 4)close
 */

public class NewTestDemo {
	
	WebDriver driver;
	
	@Test(priority=1)
	void openApp() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test(priority=2)
	void testLogoPresence() throws InterruptedException {
		
		Thread.sleep(5000);
		
		boolean s=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();	
		
		System.out.println(s);
		
	}
	
	@Test(priority=3)
	void loginApp() {
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
	@Test(priority=4)
	void close() {
		
		driver.quit();
	}
  
	
	
}
