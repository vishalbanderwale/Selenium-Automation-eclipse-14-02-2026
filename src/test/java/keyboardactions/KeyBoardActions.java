package keyboardactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) throws InterruptedException {
	
WebDriver driver=new ChromeDriver();
		
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://text-compare.com/");
			
			//driver.manage().window().maximize();
			
		WebElement t=	driver.findElement(By.xpath("//textarea[@id='inputText1']"));
		
		t.sendKeys("hello world");
		
		Actions ac=new Actions(driver);
		
		// ctrl+A
		
		ac.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		
		//ctrl+c
		
		ac.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		
		//Tab
		
		 ac.keyDown(Keys.TAB).keyUp(Keys.TAB).perform(); 
		
		//ac.sendKeys(Keys.TAB).perform(); // this also works
		
		//ctrl+v
        
		ac.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
			
		
		//ctrl+shift+A
		
	//	ac.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();
		
		
			

	}

}
