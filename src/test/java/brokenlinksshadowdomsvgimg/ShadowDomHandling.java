package brokenlinksshadowdomsvgimg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomHandling {

	public static void main(String[] args) throws InterruptedException {
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://dev.automationtesting.in/shadow-dom");
			
			driver.manage().window().maximize();
			
			// 1)element from single shadow dom
			
//			 SearchContext s=driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
//
//			 Thread.sleep(2000);
//			 
//			 
//			 String x=	 s.findElement(By.cssSelector("#shadow-element")).getText();
//			 
//			 System.out.println(x);
			
		//	2)Nested shadow dom element inside 2 dom
			
//			SearchContext firstShadowHost1=	driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
//			Thread.sleep(2000);
//			
//			SearchContext firstShadowHost2=	firstShadowHost1.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
//			Thread.sleep(2000);
//			
//		String s=	firstShadowHost2.findElement(By.cssSelector("#nested-shadow-element")).getText();
//		
//		System.out.println(s);
			
			// 3)This Element is inside 3 nested shadow DOM.
		
			SearchContext shadow0 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
			Thread.sleep(1000);
			SearchContext shadow1 = shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
			Thread.sleep(1000);
			SearchContext shadow2 = shadow1.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
			Thread.sleep(1000);
			String s=shadow2.findElement(By.cssSelector("#multi-nested-shadow-element")).getText();
			System.out.println(s);
	
	}

}
