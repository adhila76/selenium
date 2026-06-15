package testng_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dataprovider_class {
@Test(dataProvider = "dp")

public void test(String s,String n) {
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/V4/");
	
	driver.findElement(By.name("uid")).sendKeys(s);
	driver.findElement(By.name("password")).sendKeys(String.valueOf(n));
	driver.findElement(By.name("btnLogin")).click();
	
}
@DataProvider
public Object[] dp() {
	return new Object[][]
			{
		new Object[]
				{"mngr26593","12!@"},
				{"mngr654567","tAdEhEj"}};
			
}
}
