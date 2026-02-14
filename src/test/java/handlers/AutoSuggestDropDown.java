package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestDropDown {

	public static void main(String[] args) throws InterruptedException {
		
	WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://www.google.com/");
			
			driver.manage().window().maximize();
			
			driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
			
			// selecting common xpath
			
			List<WebElement>all= driver.findElements(By.xpath("(//ul[@role='listbox'])[1]/li//div[@role='option']"));
     
			System.out.println(all.size());
			
			
			Thread.sleep(8000);
			
			for(WebElement x:all) {
				if(x.getText().equals("selenium java")) {
					x.click();
					break;   // as soon as found come out of loop
				}
			}
			
			
	}

}
