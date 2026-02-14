package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver=new ChromeDriver();
		
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement x=	driver.findElement(By.xpath("//button[text()='Point Me']"));
		
		WebElement y=	driver.findElement(By.xpath("//a[normalize-space()='Laptops']"));
		
		Actions ac=new Actions(driver);
		
		Thread.sleep(5000);
		
	//	ac.moveToElement(x).moveToElement(y).click().build().perform();
		
		ac.moveToElement(x).moveToElement(y).click().perform();
		
		
		

	}

}
