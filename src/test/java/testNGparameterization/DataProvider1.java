package testNGparameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
	
	WebDriver driver;
	

	@DataProvider(name="one",indices={0,2,4})
	Object[][] dataProviderTest() {
		
		Object[][]a= {
				{"vishal123@gmail","vishal"},
			{"sonu1234@gmail.com","visla25"},
				{"singh123@gmail.com","dkdjkj23"},
				{"vishalsonu463@gmail.com","sonu143@"},
				{"so22nu1234@gmail.com","visla25"},
				{"sin21gh123@gmail.com","dkdjkj23"},
				
		};
	
		return a;
		
	}

	@BeforeClass
	  void testLogin() {
		
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		  
	  }
	 

	@Test(dataProvider="one")
	  void testSearch(String email,String password) throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='input-email']")).clear();
		driver.findElement(By.xpath("//input[@id='input-password']")).clear();
		
	driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
	driver.findElement(By.xpath("//input[@value='Login']")).click();
	
	Thread.sleep(5000);
	boolean status=	driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
	
if(status==true) {
	driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
	driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")).click();
	Assert.assertTrue(true);
}else {
	Assert.fail();
}
		  
	  }
	  
	@AfterClass
	  void logout() {
		
		driver.quit();
		  
	  }

}
