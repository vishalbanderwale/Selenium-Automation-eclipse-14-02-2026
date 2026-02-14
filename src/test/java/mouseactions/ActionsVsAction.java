package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsVsAction {

	public static void main(String[] args) throws InterruptedException {
		

		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://vinothqaacademy.com/mouse-event/?utm_source=chatgpt.com");
				
				driver.manage().window().maximize();
				
				WebElement btn=	driver.findElement(By.xpath("//button[@id='rightclick']"));
				
				
				Actions ac=new Actions(driver);
				
				
				// building/creating the action
				
		Action b=ac.contextClick(btn).build(); // build returns Action interface 
				
				Thread.sleep(5000);
				
				//performing/completing the action
				
				b.perform();
				
				Thread.sleep(8000);
				
				driver.findElement(By.xpath("//a[normalize-space()='Alert Popup']")).click();
				
	}

}
