package mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				driver.manage().window().maximize();
				
				driver.get("https://testautomationpractice.blogspot.com/");
				
				WebElement	s=driver.findElement(By.xpath("//div[@id='draggable']")); // source
				
				WebElement t=driver.findElement(By.xpath("//div[@id='droppable']")); // target
				
				Actions ac=new Actions(driver);
				
				ac.dragAndDrop(s, t).perform();
				

	}

}
