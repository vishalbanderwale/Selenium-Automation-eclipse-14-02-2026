package options;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RemoveHeadline {

	public static void main(String[] args) {
		
		//removing line - chrome is controlled by automated test software
		
		ChromeOptions op=new ChromeOptions();
		
		op.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		
		WebDriver driver=new ChromeDriver(op);
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				 
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();

	}

}
