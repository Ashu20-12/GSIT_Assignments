package dailyassignment25;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandle_Assignment1 {

	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_4b0b4df8-a360-4fbb-8b55-2eb485b694c1.html");
		Thread.sleep(2000);
		System.out.println("Main Page Title : " + driver.getTitle());;
		String mainpage = driver.getWindowHandle();
		driver.findElement(By.id("openWindow")).click();
		
		Set<String> windows = driver.getWindowHandles();
		for(String win : windows)
		{
			if (!win.equals(mainpage)) {
		        driver.switchTo().window(win);
		        break;
			}
		}
		
		String newPageTitle = driver.getTitle();
		System.out.println("New Page Title : " + newPageTitle);
		
		if(newPageTitle.equals("Selenium Assignment"))
		{
			System.out.println("New Page Title Verified Succesfully");
		}
		
		WebElement username1 = driver.findElement(By.id("username"));
		username1.sendKeys("Ashutosh");
		
		WebElement password1 = driver.findElement(By.id("password"));
		password1.sendKeys("Ashutosh#20");
		
		driver.findElement(By.id("submitBtn")).click();
		
		String result = driver.findElement(By.id("result")).getText();
		
		System.out.println(result);
		
		driver.switchTo().window(mainpage);
		
		System.out.println(driver.getTitle());
		
		
			

	}

}
