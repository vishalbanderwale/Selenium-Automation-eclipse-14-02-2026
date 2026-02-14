package locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemoWebsite {
	
	public static void main(String[] args) {
		
WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		driver.manage().window().maximize();
		
	// 1) find singup button from registration form present in FB create account 
		
		//form[@id='reg']/child::div/div[11]/button
		
	// 2) Locate first name field from signup button in fb 
		
		//button[@id='u_0_n_99']/parent::*/parent::*/div[1]/div/div[1]
		
	// 3) Identify the password from mobile number field in FB 
		
		//input[@id='u_0_h_b1']/following::div[11]
		
		//input[@id='u_0_h_b1']/following::input[2]
		
	// 4)Locate mobile number from new password
		
		//input[@id='password_step_input']/preceding::input[2]
		
	//5)Locate surname from female radio button in Fb
		
		//label[normalize-space()='Female']/parent::*/parent::*/parent::*/parent::*/div[1]/div/div[1]
		
		//label[normalize-space()='Female']/ancestor::div[2]/div[1]/div/div[1]
		
	//6)Identify the search Text box from the google search button present in google search home page 	
	 
		//div[@class='FPdoLc lJ9FBc']//input[@name='btnK']/parent::*/parent::*/parent::*/div[1]
	
	}

}
