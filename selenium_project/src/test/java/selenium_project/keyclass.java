package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://smartlabs.co.in/medlab/demo/");
driver.findElement(By.id("user_name")).sendKeys("demo");
WebElement username=driver.findElement(By.id("user_name"));
username.sendKeys(Keys.TAB);
driver.findElement(By.id("password")).sendKeys("demo1212");
WebElement password=driver.findElement(By.id("password"));
password.sendKeys(Keys.TAB);
WebElement loginbutton=driver.findElement(By.name("Login"));
loginbutton.sendKeys(Keys.ENTER);
Thread.sleep(3000);
driver.close();
	}

}
