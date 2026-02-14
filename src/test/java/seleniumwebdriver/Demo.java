package seleniumwebdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo {
	
	public static void main(String[] args) {
		
		// ChromeDriver driver=new ChromeDriver();
		
		// chrome browser
		
		// WebDriver driver=new ChromeDriver();
		
		// Edge browser
		
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.thehindu.com/news/national/kerala/kerala-local-body-polls-2025-results-live-updates/article70391419.ece");
		
		System.out.println(driver.getCurrentUrl());
		
		driver.close();
		
		//
		
		
	}

}
