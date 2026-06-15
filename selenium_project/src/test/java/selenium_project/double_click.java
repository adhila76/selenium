package selenium_project;

import java.awt.Desktop.Action;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class double_click {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://omayo.blogspot.com/");

Actions actions=new Actions(driver);

WebElement freetrial=driver.findElement(By.xpath("//button[text()=' Double click Here   ']"));

actions.doubleClick(freetrial).perform();
Alert alert =driver.switchTo().alert();

String message=driver.switchTo().alert().getText();

System.out.println("Message : "+message);
Thread.sleep(2000);
alert.accept();
alert.dismiss();
	}

}
