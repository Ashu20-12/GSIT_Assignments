package dailyassignment30;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GeeksForGeeksFooter {

	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.geeksforgeeks.org/");
		Thread.sleep(2000);
		
		List<WebElement> links = driver.findElements(By.xpath("//footer//a"));
		System.out.println("Size of footer links " + links.size());
		for(WebElement textoflink : links)
		{
			System.out.println(textoflink.getText());
		}
	}

}
