package options;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AdBlockersAndEnablingExtensions {

	public static void main(String[] args) {
		
		//enabling extensions at run time
		
		//1)download crx file 2)get the path of file 
		
		ChromeOptions op=new ChromeOptions();
		
	File file=new File("D:\\Downloads\\SelectorHubExtensionFile\\SelectorsHub-Chrome-Web-Store.crx");
		
		op.addExtensions(file);
		
		WebDriver driver=new ChromeDriver(op);
		
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				
				
				driver.get("https://text-compare.com/");
				
				driver.manage().window().maximize();
	}

}
