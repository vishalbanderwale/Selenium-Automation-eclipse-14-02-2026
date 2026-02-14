package webmethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switch {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("a[href='http://www.orangehrm.com']")).click();
		
		 Set<String> myIds=driver.getWindowHandles();
		 System.out.println(myIds);
		 
		 //Approach-1
		 
//		 
//		 List <String> x=new ArrayList(myIds);
//		 
//		String one= x.get(0);
//		String two=x.get(1);
//		
//		System.out.println(one);
//		System.out.println(two);
//		
//		driver.switchTo().window(two);
//		System.out.println(driver.getTitle());
//		
//		driver.switchTo().window(one);
//		System.out.println(driver.getTitle());
//		
		
		 //Approach-2
		 
		 for(String y:myIds) {
			String w= driver.switchTo().window(y).getTitle();
			
			if(w.equals("Human Resources Management Software | HRMS | OrangeHRM")) {
				System.out.println(driver.getCurrentUrl());
				driver.close();
			}
			
		// if we 5 widows want to close 2-3 than use
			//if(w.equals("")||w.equals("))
		
		

	}

	}
}
