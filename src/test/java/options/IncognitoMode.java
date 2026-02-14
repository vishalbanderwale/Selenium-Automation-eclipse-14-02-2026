package options;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IncognitoMode {

	public static void main(String[] args) {
		
		//opening in Incognito mode
		
ChromeOptions op=new ChromeOptions();
		
	op.addArguments("--incognito");
		
		WebDriver driver=new ChromeDriver(op);
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				 
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();


	}

}
