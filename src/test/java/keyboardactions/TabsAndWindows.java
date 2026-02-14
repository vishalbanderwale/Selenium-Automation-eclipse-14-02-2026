package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://testautomationpractice.blogspot.com/");
			
			driver.manage().window().maximize();
			Thread.sleep(5000);
			
			// new tab
			driver.switchTo().newWindow(WindowType.TAB);
			
			// new window
			
		//	driver.switchTo().newWindow(WindowType.WINDOW);
			
			driver.get("https://en.wikipedia.org/wiki/Amazon_(company)");

	}

}
