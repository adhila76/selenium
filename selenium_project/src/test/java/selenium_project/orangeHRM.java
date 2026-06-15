package selenium_project;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class orangeHRM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();

driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);


//login
driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");

driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
WebElement login=driver.findElement(By.xpath("//button[@type='submit']"));
login.submit();
	}

}
