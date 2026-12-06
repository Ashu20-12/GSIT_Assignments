package dailyassignment23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class frame_Automation {

	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		WebElement frame1 = driver.findElement(By.id("colorFrame"));
		driver.switchTo().frame(frame1);
		Thread.sleep(2000);
		WebElement colorTag = driver.findElement(By.id("colorDropdown"));
		Thread.sleep(1000);
		Select s = new Select(colorTag);
		Thread.sleep(2000);
		s.selectByVisibleText("Green");
	}

}
