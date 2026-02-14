package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorsLocator {
	
	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://demoqa.com/text-box");
	
	driver.manage().window().maximize();
	
	// tag id - tag name is optional 
	
	// driver.findElement(By.cssSelector("input#userName")).sendKeys("hello world");
	
	// tag class 
	
	// driver.findElement(By.cssSelector("input.form-control")).sendKeys("hiiii");
	
	// tag  attribute- can use any att other than id,class
	
  //	driver.findElement(By.cssSelector("input[autocomplete='off']")).sendKeys("hel....");
	
	// tag class att
	
	driver.findElement(By.cssSelector("input.mr-sm-2[placeholder=\"Full Name\"]")).sendKeys("End...");
	
	driver.close();
	}

}
