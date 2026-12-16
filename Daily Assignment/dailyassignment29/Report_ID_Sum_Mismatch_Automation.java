package dailyassignment29;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Report_ID_Sum_Mismatch_Automation {

	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(2000);
		
		List<WebElement> reportids = driver.findElements(By.xpath("//table//tr//td/a"));
		for(int i=1 ; i<=reportids.size();i++)
		{
			String name = driver.findElement(By.xpath("//table//tr["+i+"]//td[2]")).getText();
		
			WebElement eachid= driver.findElement(By.xpath("//table//tr["+i+"]//td[4]//a"));
			String reportidno = eachid.getText();
			eachid.click();
			Thread.sleep(2000);
			List<WebElement> scores = driver.findElements(By.xpath("//table//tr/td[3]"));
			int sum = 0;
			for(WebElement s : scores)
			{	
				int value = Integer.parseInt(s.getText());
				sum = sum + value;
			}

			
			int report = Integer.parseInt(reportidno);
			if(sum != report) {
		        System.out.println("Mismatch Employee: " + name);
		        System.out.println("Report ID: " + reportidno);
		        System.out.println("Sum of child scores: " + sum);
		    }
			
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(1000);
		}

	}

}
