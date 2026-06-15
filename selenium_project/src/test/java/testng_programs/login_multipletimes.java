package testng_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class login_multipletimes {
WebDriver driver;

@BeforeMethod
public void setup() {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
}
@Test(invocationCount = 5)
public void loginTest() throws InterruptedException{
	String username="standard_user";
	String password="secret_sauce";
	
	driver.findElement(By.name("user-name")).sendKeys(username);
	driver.findElement(By.name("password")).sendKeys(password);
	driver.findElement(By.name("login-button")).click();
	
	Thread.sleep(2000);
	
}
@AfterMethod
public void tearDown() {
	driver.quit();
}
}
