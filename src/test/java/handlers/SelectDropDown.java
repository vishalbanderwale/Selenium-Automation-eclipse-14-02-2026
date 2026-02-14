package handlers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver=new ChromeDriver();
		
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
	
	driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		WebElement x=driver.findElement(By.xpath("//select[@id='country']"));
		
		Select y=new Select(x);
		
		y.selectByVisibleText("Germany");
		
		Thread.sleep(5000);
		
		y.selectByVisibleText("Japan");

		Thread.sleep(5000);
		
		y.selectByIndex(5);
		
		Thread.sleep(5000);
		
y.selectByValue("india");

List<WebElement>  all =y.getOptions();

System.out.println(all.size());

//for(WebElement z:all) {
//	
//	System.out.println(z.getText());
//}

for(int i=0;i<all.size();i++) {
	System.out.println(all.get(i).getText());
}
		
		
		
	}

}
