package testNGpageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Login1 {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		
		 driver=new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 driver.manage().window().maximize();
			
	}
	
	@Test
	void testLogin() {
		PageObjClassDemo a=new PageObjClassDemo(driver);
		a.actionM1("Admin");
		a.actionM2("admin123");
		a.actionM3();
		
	Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}
	
	@AfterClass
	void logout() {
		driver.quit();
	}

}
