package dailyassignment26;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Slider_Automation {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		WebElement left = driver.findElement(By.cssSelector("input[value='20']"));
		for (int i = 0; i < 30; i++) 
		{
            left.sendKeys(Keys.ARROW_RIGHT);
		}

		WebElement right = driver.findElement(By.cssSelector("input[value='80']"));
		for (int i = 0; i < 20; i++) 
		{
            right.sendKeys(Keys.ARROW_LEFT);
		}
	}

}

