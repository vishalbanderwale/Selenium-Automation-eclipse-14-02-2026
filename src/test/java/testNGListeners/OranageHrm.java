package testNGListeners;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


//@Listeners(testNGListeners.MyListener.class)
public class OranageHrm {
	
	WebDriver driver;
	
	@BeforeClass
	void openBrowser() {
		
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
	}
	
	@Test(priority=3)
	void testLogin() {
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Assert.assertTrue(true);
	
	}
	
	@Test(priority=4)
void testVerifyLogo() {
		
String res=driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")).getText();
		
		Assert.assertEquals(res,"Dashboard");
		
	}
	
	@Test(priority=1)
	void testUrl() {
		
	String currentUrl=driver.getCurrentUrl();
	System.out.println(currentUrl);
	Assert.assertEquals(currentUrl,"https://opensource-demo.orangehrmlive.com/web/index.php/auth");
		
	}
	
	@Test(priority=2,dependsOnMethods="testUrl")
	void testTitle() {
		
		System.out.println(driver.getTitle());
		
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
		
	}
	
	@AfterClass
	void logout() {
		
		driver.quit();
		
	}
	
	
	
	

}
