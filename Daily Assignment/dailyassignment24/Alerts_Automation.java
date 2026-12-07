package dailyassignment24;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts_Automation {

	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_845984b1-ad93-430a-846d-78099578ebbe.html");
		driver.findElement(By.id("simpleAlert")).click();
		Thread.sleep(2000);
		Alert alertBox = driver.switchTo().alert();
		System.out.println(alertBox.getText());
		alertBox.accept();
		
		Thread.sleep(2000);
		
		driver.findElement(By.name("confirmAlert")).click();
		Thread.sleep(2000);
		Alert confirmBox = driver.switchTo().alert();
		System.out.println(confirmBox.getText());
		confirmBox.dismiss();
		
		Thread.sleep(2000);
		
		driver.findElements(By.tagName("button")).get(2).click();
		Thread.sleep(2000);
		Alert promptBox = driver.switchTo().alert();
		System.out.println(promptBox.getText());
		promptBox.sendKeys("Ashutosh");
		promptBox.accept();
		
		String result = driver.findElement(By.id("result")).getText();

		System.out.println(result);
	}

}
