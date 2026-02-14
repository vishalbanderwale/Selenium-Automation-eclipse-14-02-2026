package javascriptexecutordemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
			
			driver.manage().window().maximize();
			
			JavascriptExecutor js=(JavascriptExecutor)driver;
			
			//1)scroll down by pixel number
			
//			js.executeScript("window.scrollBy(0,3000)", "");
//			System.out.println(js.executeScript("return window.pageYOffset;"));
			
			//2)scroll the page till the element is visible 
			
//			WebElement s=driver.findElement(By.xpath("//td[normalize-space()='Pakistan']"));
//			
//			js.executeScript("arguments[0].scrollIntoView()", s);
//			System.out.println(js.executeScript("return window.pageYOffset;"));
			
			//3)scroll the page till the end
			
			js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
			System.out.println(js.executeScript("return window.pageYOffset;"));
			
			Thread.sleep(5000);
			
			// 4)going back to top inital position
			
			js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
			System.out.println(js.executeScript("return window.pageYOffset;"));
			
		
			
	}

}
