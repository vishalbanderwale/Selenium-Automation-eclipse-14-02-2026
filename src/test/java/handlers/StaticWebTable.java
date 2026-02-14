package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	public static void main(String[] args) throws InterruptedException {
		
WebDriver driver=new ChromeDriver();

// Static web table -no of rows ,coloumns,data - wont change fixed
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://testautomationpractice.blogspot.com/");
			
			driver.manage().window().maximize();
			
			// total no of rows in a table
			
			List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));// if have multiple tables
			
			//driver.findElements(By.tagName("tr"));// if have single tab in web page
			
			System.out.println(rows.size()); //7
			
			// 2)total no of columns in a table
			
			List<WebElement> col =driver.findElements(By.xpath("//table[@name='BookTable']//th"));
			
			System.out.println(col.size());
			
			//3)Read data from specific row and column (5th row and 1st column)
			
			
			//table[@name='BookTable']//tr[5]/td[1]
			
		String bookName=	driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText();	
			
			System.out.println(bookName);
			
			//4)Read the data from all rows and columns
			
			for(int r=2;r<=rows.size();r++) {
				
				for(int c=1;c<=col.size();c++) {
					
String values=		driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+c+"]")).getText();		
				
System.out.print(values+"\t");
				}
				System.out.println();
			}
			
			//5) print book names whose author is mukesh
			
			for(int r=2;r<=rows.size();r++) {
				
		String a=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+2+"]")).getText();		
		
	//	System.out.println(a); // author names
		
		if(a.equals("Mukesh")) {
			
	String b=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+1+"]")).getText();		
			
	System.out.println(b);
			
			}
			
			}
			
			//6) find total price of all the books
			
			int result=0;
			
			for(int r=2;r<=rows.size();r++) {
				
	String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]/td["+4+"]")).getText();
				
		 result=result+Integer.parseInt(price);
		
			
			}
			
			System.out.println(result);
			
			

	}

}
