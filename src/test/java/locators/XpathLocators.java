package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class XpathLocators {
	
	public static void main(String [] args) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://automationexercise.com/");
		
		driver.manage().window().maximize();
		
		// automated absoulte xpath from Dev tool
		
	//	/html/body/header/div/div/div/div[1]/div/a/img 
		
//boolean s=driver.findElement(By.xpath("/html/body/header/div/div/div/div[1]/div/a/img")).isDisplayed();		
//		
//System.out.println(s);

		
// - automated relative xpath from Dev tool

//*[@id="header"]/div/div/div/div[1]/div/a/img 
		
//boolean s= driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[1]/div/a/img ")).isDisplayed();
//
//System.out.println(s);
		
		// manual relative xpath - own xpath 
		
		// syntax : //tagname[@att='value']; || //*[@att='value'];
		
		// xpath with one attribute
		
//driver.findElement(By.xpath("//a[@href='/products']")).click();
		
		// xpath with multiple attribute
		
// driver.findElement(By.xpath("//button[@type='button'] [@class=\"btn btn-success\"]")).click();
	
		// xpath using AND OR Operators
		
//driver.findElement(By.xpath("//input[@type='email' and @id='susbscribe_email']")).sendKeys("vishal@gmail");
	
 //driver.findElement(By.xpath("//input[@placeholder='Your email address'or @type='email']")).sendKeys("sonu@gm");
	
       // xpath with inner text using text() method
		
//	driver.findElement(By.xpath("//span[text()='Automation']"))
	
	// xpath with contains method
	
 // boolean x=driver.findElement(By.xpath("//img[contains(@alt,'Website for ')]")).isDisplayed();
 
 // System.out.println(x);
		
		// xpath with starts-with

//boolean y=driver.findElement(By.xpath("//img[starts-with(@alt,'Web')]")).isDisplayed();
		
//System.out.println(y);
		
		
	
	
	}

}
