package brokenlinksshadowdomsvgimg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		
		
		
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6000));
		
		driver.get("http://www.deadlinkcity.com/");
			
			driver.manage().window().maximize();
			
			//finding and handling broken linnks
			
			//1)veriffy if Link as HREF attribute
			
			List<WebElement> all= driver.findElements(By.tagName("a"));	
			
			int num=0;
			
		//	x.getAttribute("href")- return null if no value found so we are using ==
			
			for(WebElement x:all) {
				
				if(x.getAttribute("href")==(null)||x.getAttribute("href").isEmpty()) {
					
					System.out.println("no resources found so broken link");
					
					continue; //skipping the value
				}
				
				//2) Hit the URL
				
				try {
					URL url=new URL(x.getAttribute("href")); //converting from string to URL format 
					
					//opening connection to server
					
					HttpURLConnection	s=(HttpURLConnection) url.openConnection();
					
					s.connect(); //connecting to server and sending request to server
					
					
					// 3)checking the status code >=400 is broken link
					
					if(s.getResponseCode()>=400) {
						
						System.out.println("broken link");
						num++; // no of broken links
						
					}else {
						
						System.out.println("Not a Broken link");
					}
					
					
				}catch(Exception e) {
					System.out.println("expection occured"+e);
				}
				
				
				
				
			}	
			
			System.out.println("no of broken links"+num);
			
			

	}

}
