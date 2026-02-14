package screenshots;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShots {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://demo.nopcommerce.com/");
				
				driver.manage().window().maximize();
				
				TakesScreenshot st=(TakesScreenshot) driver;
				
//				//full screenshot
//				
//				File selectedFile =st.getScreenshotAs(OutputType.FILE);
//				
//				File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
//				
//				selectedFile.renameTo(targetFile);
				
				//specific section screenshot
				
//				WebElement s= 	driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']//div[@class='item-grid']"));
//				
//	 File selectedFile=s.getScreenshotAs(OutputType.FILE);
//	 
//	 File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\specificsection.png");
//	 
//	 selectedFile.renameTo(targetFile);
	 
				
				//capturing particular single webelement 
	 
		WebElement s= 	driver.findElement(By.xpath("(//img[@class='slider-img'])[1]"));
		
	 File selectedFile=s.getScreenshotAs(OutputType.FILE);
	 
	 File targetFile=new File(System.getProperty("user.dir")+"\\screenshots\\singleelement.png");
	 
	 selectedFile.renameTo(targetFile);
				
				
				
				
				
				
				

	}

}