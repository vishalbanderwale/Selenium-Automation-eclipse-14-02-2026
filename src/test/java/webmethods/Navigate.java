package webmethods;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
	
		
		WebDriver driver=new ChromeDriver();
		
		// using implict wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		
		driver.manage().window().maximize();
		
		// navigate.to
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		
		// can use URL obj also
		
//		URL myUrl=new URL("https://testautomationpractice.blogspot.com/");
//		driver.navigate().to(myUrl);
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		Thread.sleep(5000);
		
		//navigate.back
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		//navigate.forward
		
		driver.navigate().forward();
		
		//navigate.refres
		
		driver.navigate().refresh();
		
		driver.close();
		
		
		
		

	}

}
