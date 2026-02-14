package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	
	public static void main(String[] args) {
		
		// lauching the browser
		
		WebDriver driver=new ChromeDriver();
		
		// driver.get("https://demoqa.com/text-box");
		
		driver.get( "https://practice-automation.com/form-fields/"); // - for links 
		
		driver.manage().window().maximize();	
		
		// by ID
		
//	driver.findElement(By.id("userName")).sendKeys("hello");

//boolean s=driver.findElement(By.id("userName")).isDisplayed(); // returns booelan

//System.out.println(s);

// by link

 // driver.findElement(By.linkText("Courses")).click();
		
		// for multiple header links
		
		
		// when hover on findElem it show returning list of web elem so we used list 
		
		// by className
		
		List <WebElement> r=driver.findElements(By.className("menu-item"));
        
		
		System.out.println("no of header links : "+r.size()); // counting the no of links using size method of list
	
            // by tagName
		
		// finding no of links by tagname a(anchor tage name)
		
		List<WebElement> x=driver.findElements(By.tagName("a"));
		
		System.out.println("total no of all links :" + x.size());
		
		// total no of images
		
		List<WebElement> y=driver.findElements(By.tagName("img"));
		
		System.out.println("total no of images :" + y.size());
		
		
	}

}
