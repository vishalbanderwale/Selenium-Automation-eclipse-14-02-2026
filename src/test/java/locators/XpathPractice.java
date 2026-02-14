package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathPractice {
	
	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://portfolio.rediff.com/money/jsp/daily_gainer.jsp");
		
		driver.manage().window().maximize();
		
		// 1)self 
		
		//normalize-space()- it removes unwanted space 
		
		//driver.findElement(By.xpath("//a[text()='Prime Industries']/self::a")).click();
		
		// 2)parent 
		
//String s=driver.findElement(By.xpath("//a[text()='Prime Industries']/parent::td")).getText();

//System.out.println(s);
		
		// 3)ancestor childs (gives ancenstor no of childs)
		
	//	int s=	driver.findElements(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr/child::td")).size();


	//	System.out.println(s);
		
		// 4)ancestor  (parent ,grand parent,great-grand parent , all above elements till HTML)
		
	//	String text= driver.findElement(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr")).getText();
		
	//	System.out.println(text);
		
		// 5)descendent- child's child(child,grand child,great-grand children , all below elements of node)
		
	//	List<WebElement> s=driver.findElements(By.xpath("//a[text()='Prime Industries']/ancestor::tr/descendant::*"));
		
	//	System.out.println(s.size());
		
		//6)Following- selects everything in the document after the closing tag of the current node
		
		
	//	List<WebElement> s =driver.findElements(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr/following::tr"));
	   
	//	System.out.println(s.size());
		
		// 7)Following-sibilings - select all siblings after current node
//
//List<WebElement> s  =driver.findElements(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr/following-sibling::tr"));
//		
//		System.out.println(s.size());
		
	//	8)Preceding - select all node that appear before the current node in the document 

// List<WebElement> s =  driver.findElements(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr/preceding::tr"));
		
		//System.out.println(s.size());
		
//		9)Preceding-sibling - selects all siblings before the current node

List<WebElement> s = driver.findElements(By.xpath("//a[contains(text(),'Prime Industries')]/ancestor::tr/preceding-sibling::tr"));

		System.out.println(s.size());
	
	}

}
