package javascriptexecutordemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
			
			driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();
				
				WebElement a=driver.findElement(By.xpath("//input[@id='name']"));
				
				JavascriptExecutor js=(JavascriptExecutor)driver;
				
				//Insted of send keys
				
				js.executeScript("arguments[0].setAttribute('value','vishalsingh')", a);
				
				//Insted of click action
				
				WebElement c=driver.findElement(By.xpath("//a[normalize-space()='PlaywrightPractice']"));
				
				Thread.sleep(5000);
				
				js.executeScript("arguments[0].click()", c);
				
				
		

	}

}
