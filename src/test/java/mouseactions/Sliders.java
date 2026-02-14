package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sliders {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();
				
				//capturing first button of slider
				
//				WebElement one=driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
//				
//			System.out.println(one.getLocation());	 // (974, 2024)
//			
		Actions ac=new Actions (driver);
//			
//			ac.dragAndDropBy(one, 50, 0).perform();
//			
//			System.out.println(one.getLocation());	
			
			//capturing second button of slider
			
			WebElement two=driver.findElement(By.xpath("//div[@id='HTML7']//span[2]"));
			
			System.out.println(two.getLocation());	 // (1104, 2024)
		
			
		ac.dragAndDropBy(two, -100, 0).perform();
		
		System.out.println(two.getLocation());
			
		

	}

}
