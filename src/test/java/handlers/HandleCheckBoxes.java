package handlers;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		
		// Handling checkboxes
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
	
		// handling single  check boxes
		
//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
     // handling multiple check boxes

List<WebElement> x=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		//System.out.println(x);

//x.get(0).click();

// extracting the elements from List collection - approach -1

//    for(WebElement y:x) {
//    	
//    y.click(); // will select all the check boxes
//     
//    }
    
    // approach -2
    
//    for(int i=0;i<x.size();i++) {
//    	x.get(i).click();
//    }
	

//Thread.sleep(5000);

// unchecking last three check boxes - formula (no of check box - how many want to uncheck box)

// 7-3=4;

//for(int i=4;i<x.size();i++) {
//	
//	x.get(i).click();
//	
//}

//Thread.sleep(5000);

// uncheckig first three check boxes

//for(int i=0;i<3;i++) {
//	x.get(i).click();
//}
//
//Thread.sleep(5000);

// unchecking random check boxes by clicking again on check box


// 1) selecting 3 check boxes

for(int i=0;i<3;i++) {
x.get(i).click();
}

// 2) unchecking selected chechbox

Thread.sleep(5000);

for(int i=0;i<x.size();i++) {
	
	if(x.get(i).isSelected()) {
		x.get(i).click();
	}
	
	
	
}
	}

	
}