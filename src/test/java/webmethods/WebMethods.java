package webmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebMethods {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		// get("Url")- open URL in browser
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		// return  title of the page
		
	System.out.println(driver.getTitle()); // OrangeHRM
	
	// return current url od the page
	
System.out.println(driver.getCurrentUrl()); //https://opensource-demo.orangehrmlive.com/web/index.php/auth/login

// return source code of the page above  inspect option - view page source
//source code   is return by server but browser connvert it to UI 

System.out.println(driver.getPageSource());

// return Dyanmic  ID of single browser window which keeps changing

// System.out.println(driver.getWindowHandle());

Thread.sleep(5000);

// selenium will find elements very fast before all the elements are loaded
// so we need to use wait methods



driver.findElement(By.cssSelector("a[href='http://www.orangehrm.com']")).click(); // open new browser window

// return Id's of multiple browser windows

System.out.println(driver.getWindowHandles());

Thread.sleep(8000);
driver.quit();
		
	}

}
