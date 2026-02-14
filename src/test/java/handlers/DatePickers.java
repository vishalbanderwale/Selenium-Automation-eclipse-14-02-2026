package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickers {
	
	// we must write methods outside main method and pass in main method
	
	
	static void comaparingDate(WebDriver driver,String expectedMonth,String expectedDate,String expectedYear) {
		
		// comparing month & year
		
		while(true) {
			
	String	month=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
				
	String year=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
					
		if(expectedMonth.equals(month) && expectedYear.equals(year)) {
			
			
					break;  // comes out of while loop
					
				}
		
		// can write else also not required usually 
		
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}

		//comparing future date
		
		List<WebElement> all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
	
		// for past date click on the previous icon button
		
	for(WebElement z:all) {
		
		if(z.getText().equals(expectedDate)) {
			
		z.click();
		break;   // dont need to compare other dates if expected date found 
			
		}
	}
	}
	
	

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://jqueryui.com/datepicker/");
				
				driver.manage().window().maximize();
				
				
				driver.switchTo().frame(0);
				
				// method -1 for simple datapickers
				// (mm/dd/yyy)
			
				//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("11/04/1999"); 
				
			
				
				//method-2 
				
				driver.findElement(By.xpath("//input[@id='datepicker']")).click();
				
				String expectedMonth="November";
				String expectedDate="4";
				String expectedYear="2027";
				
				
				comaparingDate(driver,expectedMonth,expectedDate,expectedYear);
				
				// we can pass parmaters directly also without declaring variables
				
				//  comaparingDate(driver,"November","4","2027");
				

	}

}

