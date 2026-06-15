package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class login_verfication {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.firefoxdriver().setup();
WebDriver driver=new FirefoxDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

WebElement account=driver.findElement(By.xpath("(//span[@class='label'])[3]"));
account.click();

WebElement login=driver.findElement(By.xpath("//a[@title='Log In']"));
login.click();

WebElement email=driver.findElement(By.id("email"));
email.sendKeys("liamcarl143@gmail.com");

WebElement password=driver.findElement(By.name("login[password]"));
password.sendKeys("liamcarl@123");

WebElement log_in=driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
log_in.click();

String message=driver.findElement(By.xpath("//strong[text()='Hello, Liam james carl!']")).getText();
System.out.println(message);


Thread.sleep(2000);
driver.close();
	}

}
