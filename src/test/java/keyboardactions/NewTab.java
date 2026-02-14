package keyboardactions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NewTab {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
			
			driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();
				
	WebElement p=driver.findElement(By.xpath("//a[normalize-space()='PlaywrightPractice']"));
	
	Actions ac=new Actions(driver);
	
	ac.keyDown(Keys.CONTROL).click(p).keyUp(Keys.CONTROL).perform();
	
	Set<String>s=driver.getWindowHandles();
	
		System.out.println(s);	
		
		List<String> a=new ArrayList <String>(s);
			
	//	System.out.println(a.get(1));
		
//	for(String x:a) {
//		
//		if(driver.getTitle().equals("Automation Testing Practice: PlaywrightPractice")) {
//			
//			driver.switchTo().window(x);
//			Thread.sleep(5000);
//			driver.findElement(By.xpath("//a[normalize-space()='Online Trainings']")).click();
//			
//		}
//		
//	}
		
		// we can directly use this also for switiching to child page
		
		driver.switchTo().window(a.get(1));
		
		driver.findElement(By.xpath("//a[normalize-space()='Online Trainings']")).click();
	
// switiching back to playwrightpractice page again
		
		driver.switchTo().window(a.get(0));

	}

}
