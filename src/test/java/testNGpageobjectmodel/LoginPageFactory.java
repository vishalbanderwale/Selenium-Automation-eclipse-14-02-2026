package testNGpageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactory {
	
WebDriver driver;
	
	//constructor
	
LoginPageFactory(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//locators
	
	//driver.findElement(By.xpath("")).sendkeys("");
	
	//capturing only locators and storing in variable

//By one=By.xpath("//input[@placeholder='Username']");

//@FindBy(xpath="//input[@placeholder='Username']") //Approach-1

@FindBy(how=How.XPATH,using="//input[@placeholder='Username']")
WebElement one;

@FindBy(xpath="//input[@placeholder='Password']")
WebElement two;

@FindBy(xpath="//button[normalize-space()='Login']")
WebElement three;


//action method

void actionM1(String username) {
	one.sendKeys(username);
}

void actionM2(String pass) {
	two.sendKeys(pass);
}

void actionM3() {
	three.click();;
}

}
