package testng_programs;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class before_after {
public String baseUrl="https://www.browserstack.com/";
public WebDriver driver;
@BeforeTest
public void launchBrowser() {
	System.out.println("launching chrome browser");
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.browserstack.com/");
}
@Test
public void verifyhomepagetitle() {
	String expectedTitle="Most Reliable App & Cross Browser Testing Platform | BrowserStack";
	String actualTitle=driver.getTitle();
	assertEquals(actualTitle,expectedTitle);
}
@AfterTest
public void  terminateBrowser() {
	driver.close();
}
}
