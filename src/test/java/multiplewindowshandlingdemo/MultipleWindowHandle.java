package multiplewindowshandlingdemo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandle {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://the-internet.herokuapp.com/");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//a[normalize-space()='Multiple Windows']")).click();

		driver.findElement(By.xpath("//a[normalize-space()='Click Here']")).click();

		Set<String> s = driver.getWindowHandles();
		
		System.out.println(s);

		Iterator<String> x = s.iterator();

		String parentId = x.next(); // parent window

		driver.switchTo().window(x.next()); // child window
		
	String y=	driver.findElement(By.xpath("//h3[normalize-space()='New Window']")).getText();
		
	System.out.println(y);
	
		driver.switchTo().window(parentId);
		
	String z=	driver.findElement(By.xpath("//h3[normalize-space()='Opening a new window']")).getText();

	System.out.println(z);
	
	}

}
