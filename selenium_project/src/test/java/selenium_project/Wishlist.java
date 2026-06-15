package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Wishlist {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.firefoxdriver().setup();
WebDriver driver=new FirefoxDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

WebElement account1=driver.findElement(By.xpath("(//span[@class='label'])[3]"));
account1.click();

WebElement login=driver.findElement(By.xpath("//a[@title='Log In']"));
login.click();

WebElement email=driver.findElement(By.id("email"));
email.sendKeys("liamcarl143@gmail.com");

WebElement password=driver.findElement(By.name("login[password]"));
password.sendKeys("liamcarl@123");

WebElement log_in=driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
log_in.click();

WebElement TV=driver.findElement(By.xpath("(//a[@class='level0 '])[2]"));
TV.click();

WebElement samsung=driver.findElement(By.xpath("(//a[@class='link-wishlist'])[2]"));
samsung.click();

Thread.sleep(2000);
driver.close();
	}

}
