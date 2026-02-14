package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropPractice {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		
		//driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		
		driver.get("https://testautomationpractice.blogspot.com/");
			
			driver.manage().window().maximize();
			
//			WebElement 	x=driver.findElement(By.xpath("//select[@id='country-list']"));
			
//			
//			Select y=new Select(x);
//			
//			//all options count
//			
//			System.out.println(y.getOptions().size());
//			
//			// print all the options
//			
//			List<WebElement>	all=y.getOptions();
//			
//			for(WebElement z:all) {
//				System.out.println(z.getText());
//			}
//			
//			//select one option
//			
//			y.selectByIndex(3);
			
			
			
			WebElement x=	driver.findElement(By.xpath("//select[@id='colors']"));
			Select y=new Select(x);
			
			List<WebElement>all	=y.getOptions();
			
			for(WebElement z:all) {
				if(z.getText().equals("Red")||z.getText().equals("White")) {
					z.click();
				}
			}
	}

}
