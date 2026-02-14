package webmethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wait {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver=new ChromeDriver();
	
	// implict wait
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
	
	
		System.out.println(driver.getCurrentUrl());
		
		driver.findElement(By.cssSelector("a[href='http://www.orangehrm.com']")).click();
		

		driver.close();
	
	}

}
