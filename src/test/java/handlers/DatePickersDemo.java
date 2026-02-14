package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickersDemo {
	
	
	static void datePicker(WebDriver driver,String date,String month,String year) {
		

		// month 
		
	WebElement m=	driver.findElement(By.xpath("//select[@aria-label='Select month']"));
	
	Select s= new Select(m);
	
s.selectByVisibleText(month); // expected month

    // year

WebElement y=driver.findElement(By.xpath("//select[@aria-label='Select year']"));

Select s1=new Select(y);

s1.selectByVisibleText(year); // expected year

//date

List<WebElement>all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr/td/a"));
	
		for(WebElement z:all) {
			
		if(z.getText().equals(date)) {
			
			z.click();
		}
			
		}
			
		
		
	}

	public static void main(String[] args) {
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://testautomationpractice.blogspot.com/");
				
				driver.manage().window().maximize();
				
				driver.findElement(By.xpath("//input[@id='txtDate']")).click();
			
				
//				String ExpectedDate="4";
//				String Expectedmonth="Dec";
//				String ExpectedYear="2028";
				
				
				//datePicker(driver,"6","Dec","2030");
				
				datePicker(driver,"6","Dec","2019");
				

	}

}
