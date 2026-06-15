package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class loginmultiple_times {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
for(int i=1;i<=5;i++) {
	WebDriver driver=new ChromeDriver();
	
	try {
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(1000);
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		Thread.sleep(2000);
		
	}
	catch(Exception e) {
		System.out.println("Error on iteration "+ i +":"+e.getMessage());
	}
	finally {
		driver.quit();
	}
}
	}

}
