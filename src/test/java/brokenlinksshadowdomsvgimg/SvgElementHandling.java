package brokenlinksshadowdomsvgimg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SvgElementHandling {

	public static void main(String[] args) {
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
			
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
			
			driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
			
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			//identify the SVG element we need to use name() method cant use direct or standard xpath
			
			driver.findElement(By.xpath("(//*[name()='svg'][@role='presentation'])[5]")).click();
			

	}

}
