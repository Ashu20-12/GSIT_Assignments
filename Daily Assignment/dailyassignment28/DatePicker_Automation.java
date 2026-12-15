package dailyassignment28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DatePicker_Automation {

	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.oyorooms.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("c-1pfksjl")).click();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement click = driver.findElement(By.xpath("//div[@class='DateRangePicker__PaginationArrowIcon DateRangePicker__PaginationArrowIcon--next']"));
		for(int i=1 ; i<=3 ; i++)
		{
			click.click();
			Thread.sleep(1000);
		}
		driver.findElement(By.xpath("(//div//span[text()=10])[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div//span[text()=12])[1]")).click();

	}

}
