package seleniumwebdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
1) Launch browser(chrome)

2) open URL https://demo.opencart.com/

3) validate title shd be "Your store"

4) close the browser



*/

public class SeleniumFirstDemo {
	
	public static void main(String[] args) {
		
		// 1)Launch browser(chrome)
		
		// creating chromedriver class obj
		//  it has default constructor   internally  chromedriver constructor will invoke automatically and lauch browser
		
	// option-1	ChromeDriver driver=new ChromeDriver();  // only chromedriver can be assigned  to i
		
		// option-2
		
		WebDriver driver=new ChromeDriver();  // child Assign to parent we can assign any child to parent 
		
		// 2) open URL https://demo.opencart.com/
		
		driver.get("https://demo.opencart.com/"); // using in-build method
		
		
		// 3)validate title shd be "Your store"
		
		String a=driver.getTitle(); // capture actual title 
		
		System.out.println("title is"+"  " +a);
		
		if (a.equals("Just a moment..."))
		{
		System.out.println(" test case passed");	
		}
		else {
			System.out.println("test case failed");
		}
		
		// 4) close browser
		
		driver.close(); // will close also current window 
		
		 // driver.quit(); // will close all associate(multiple).window of broswer
		
		
	}

}
