package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class XpathPractice2 {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://portfolio.rediff.com/money/jsp/daily_gainer.jsp");
		
		driver.manage().window().maximize();
		
		// self
		
	//	driver.findElement(By.xpath("//a[text()='Prime Industries']/self::a")).click();
		
		//parent
		
	//String s=	driver.findElement(By.xpath("//a[text()='Prime Industries']/parent::td")).getText();
		// System.out.println(s);
		
		// child
		
//		List<WebElement> s=driver.findElements(By.xpath("//a[text()='Prime Industries']/parent::td/*"));
//		System.out.println(s.size()); // 1 child- Prime Industries
		
//		String s=driver.findElement(By.xpath("//a[text()='Prime Industries']/ancestor::tr")).getText();
//		System.out.println(s); // Prime List<A>stries X 35.00 40.70 + 16.29
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/*"));
//		System.out.println(s.size()); // 5
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/child::td"));
//		System.out.println(s.size()); // 5
		
		// Ancestors
		
//		List<WebElement> s=driver.findElements(By.xpath("//a[text()='NDA Securities']/ancestor::*"));
//		System.out.println(s.size()); 
		
//		List<WebElement> s=driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::*"));
//		System.out.println(s.size()); 
		
		
		//Descendant

//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/descendant::*"));
//				System.out.println(s.size()); // 7
		
		//Following
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/following::*"));
//		System.out.println(s.size()); // 20587
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/following::tr"));
//		System.out.println(s.size()); //2591
 
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/parent::td/following::*"));
//		System.out.println(s.size()); // 20592

		//Following-siblings
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/following-sibling::*"));
//	System.out.println(s.size()); // 2551
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/following-sibling::tr"));
//		System.out.println(s.size()); // 2551

		//Preceding 
//		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/preceding::*"));
//		System.out.println(s.size()); // 205
//		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/preceding::tr"));
//		System.out.println(s.size()); // 6
		
		//Preceding-sibling
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/preceding-sibling::*"));
//		System.out.println(s.size()); // 5
		
//		List<WebElement> s=	driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/preceding-sibling::tr"));
//		System.out.println(s.size()); // 5
		
	}

}
