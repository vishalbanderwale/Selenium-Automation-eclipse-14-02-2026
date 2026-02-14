package handlers;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
	
WebDriver driver=new ChromeDriver();
		
		//driver.get("https://demoqa.com/alerts");

driver.get("http://the-internet.herokuapp.com/javascript_alerts");
		
		driver.manage().window().maximize();
		
		// 1) simple alert - accept(OK Button)	 

//		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
//		
//		Thread.sleep(5000);
//		
//Alert myAlert=driver.switchTo().alert();
//
//System.out.println(myAlert.getText());
//
//myAlert.accept();
		
		// 2)confirmation alert - accept(OK Button) and dismiss (Cancel Button)
		
//		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
//		
//		Thread.sleep(5000);
//		
//		Alert myAlert=driver.switchTo().alert();
//		
//		
//		System.out.println(myAlert.getText());
//		
//		myAlert.dismiss();
		
		
		
		// 3) prompt alert - input box send keys in alert
		
		// ok will capture the text
		
		// cancel will  return treat as null/no input 
		
//		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
//		
//		Alert myAlert=driver.switchTo().alert();
//		
//		myAlert.sendKeys("hello world");
//		
//		Thread.sleep(9000);
//		
//		myAlert.dismiss();
		
		

	}

}
