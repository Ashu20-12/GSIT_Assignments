package dailyassignment22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Form_Automation1 {

	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		Thread.sleep(1000);
		driver.findElement(By.id("username")).sendKeys("gsit");
		Thread.sleep(2000);
		driver.findElement(By.name("pass")).sendKeys("gsit@123");
		Thread.sleep(2000);
		List<WebElement> colors = driver.findElements(
                By.xpath("//input[@type='checkbox']"));

        for (WebElement color : colors) {

            if (color.isSelected()) {
                color.click();
            }
        };
	}

}
