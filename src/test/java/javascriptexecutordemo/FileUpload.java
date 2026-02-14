package javascriptexecutordemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		
			driver.manage().window().maximize();
			
			//single file upload
			
			driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\Downloads\\Info (1).txt");
			
			//multiple file upload - have to write teo different findelemnts
			
			String s1="D:\\Downloads\\Info (1).txt";
			String s2="C:\\Users\\Vishal Singh\\OneDrive\\Desktop\\oracle interview questions.txt";
			
			driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(s1+"\n"+s2);
			
			
			

	}

}
