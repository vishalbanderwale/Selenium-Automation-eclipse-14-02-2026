package testNGpageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageObjClassDemo {
	
	WebDriver driver;
	
	//constructor
	
	PageObjClassDemo(WebDriver driver){
		
		this.driver=driver;
		
	}
	
	//locators
	
	//driver.findElement(By.xpath("")).sendkeys("");
	
	//capturing only locators and storing in variable

By one=By.xpath("//input[@placeholder='Username']");
By two=By.xpath("//input[@placeholder='Password']");
By three=By.xpath("//button[normalize-space()='Login']");

//action method

void actionM1(String username) {
	driver.findElement(one).sendKeys(username);
}

void actionM2(String pass) {
	driver.findElement(two).sendKeys(pass);
}

void actionM3() {
	driver.findElement(three).click();;
}

	

}
