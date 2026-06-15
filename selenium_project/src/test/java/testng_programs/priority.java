package testng_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class priority {
WebDriver driver;
@Test(priority = 2)
public void test1() throws InterruptedException {
	driver.get("https://smartlabs.co.in/medlab/demo/");
	driver.findElement(By.id("user_name")).sendKeys("demo");
	driver.findElement(By.id("password")).sendKeys("demo1212");
	driver.findElement(By.name("Login")).click();
	Thread.sleep(2000);
	driver.close();
	
}
@Test(priority = 1)
public void test2() throws InterruptedException {
	
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();

}
}
