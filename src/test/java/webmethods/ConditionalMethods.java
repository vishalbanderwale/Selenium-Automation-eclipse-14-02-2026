package webmethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
	// isDisplayed 
		
	Boolean	s=driver.findElement(By.linkText("GUI Elements")).isDisplayed();
	
	System.out.println(s);
	
	//isEnabled // i/p fields,buttons,radio button
	
	Boolean x=driver.findElement(By.xpath("//input[@placeholder='Enter Name']")).isEnabled();
	
	System.out.println(x);
	
	
	
	//isSelected : radio buttons,drop downs , check box
	
	WebElement	z=driver.findElement(By.cssSelector("#female"));
		
		Boolean	y=z.isSelected();
	
	System.out.println("before selection"+" "+y);
	
	z.click();
	
	Boolean i=z.isSelected();
	System.out.println("after selection"+" "+i);
	
	//before
	
	WebElement g=driver.findElement(By.xpath("//input[@id='sunday']"));
	
	System.out.println("before"+"...."+g.isSelected());
	
	// after 
	
	g.click();
	
	System.out.println("after"+"....."+g.isSelected());
	

	driver.close();
	
	}
}
