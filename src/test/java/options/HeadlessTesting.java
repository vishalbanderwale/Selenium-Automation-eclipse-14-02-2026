package options;

import java.time.Duration;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {

	public static void main(String[] args) {
		
		
		ChromeOptions op=new ChromeOptions();
		
		op.addArguments("--headless=new");
		
		WebDriver driver=new ChromeDriver(op);
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();
				
			String s=	driver.getTitle();
			
			if(s.equals("Automation Testing Practice")) {
				System.out.println("test case passed");
			}else {
				System.out.println("test case failed");
			}
				
				

	}

}
