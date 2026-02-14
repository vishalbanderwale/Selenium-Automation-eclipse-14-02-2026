package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://vinothqaacademy.com/mouse-event/?utm_source=chatgpt.com");
				
				driver.manage().window().maximize();
				
				WebElement btn=	driver.findElement(By.xpath("//button[@id='rightclick']"));
				
				
				Actions ac=new Actions(driver);
				
				ac.contextClick(btn).perform();
				
				Thread.sleep(8000);
				
				driver.findElement(By.xpath("//a[normalize-space()='Alert Popup']")).click();
				
				
				
				
				
				

	}

}
