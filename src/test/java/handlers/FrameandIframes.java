package handlers;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameandIframes {

	public static void main(String[] args) throws InterruptedException {
		
		
WebDriver driver=new ChromeDriver();

driver.get("https://ui.vision/demo/webtest/frames/");
		
		driver.manage().window().maximize();
		
		// Handling frame1
		
		// switching to frame first and performing actions
		
		WebElement 	x=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		
		driver.switchTo().frame(x);
		
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("hello world");
		
		driver.switchTo().defaultContent(); // go  back to web page  from frame-1
		
		// frame-2
		
		WebElement y=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		
		driver.switchTo().frame(y);
		
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("frame-2 hi");

		driver.switchTo().defaultContent();
		
		//frame-3
		
		WebElement z=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(z);
		
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("frame-3 hi");
		
		// handling iframe inside the frame 
		
		driver.switchTo().frame(0); // index:0
		
		driver.findElement(By.xpath("//div[@id='i21']")).click();
		
		driver.switchTo().defaultContent();
		
		//frame-5
		
		WebElement w=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(w);
		
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("frame-5 hi ");
		
		driver.findElement(By.xpath("//a[@href='https://a9t9.com']")).click();
		
		
	
		
		
	}

}
