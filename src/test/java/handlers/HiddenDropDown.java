package handlers;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropDown {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			driver.findElement(By.xpath("//a[@href='/web/index.php/pim/viewPimModule']")).click();
			
			driver.findElement(By.xpath("(//div[@class='oxd-select-wrapper'])[3]/div/div/i")).click();

	}

}
