package testng_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class facebook_test {
public WebDriver driver;

@BeforeMethod
public void setup() {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");

}
@DataProvider(name= "testdata")
public Object[][] getData(){
return new Object[][] {
	{"user1","123"},
	{"user2","456"},
	{"user3","789"}};
}
@Test(dataProvider = "testdata")
public void login(String username,String password) {
	driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys(username);
	driver.findElement(By.id("_R_1hmkqsqppb6amH1_")).sendKeys(password);
	driver.findElement(By.xpath("(//span[@class='x1lliihq x193iq5w x6ikm8r x10wlt62 xlyipyv xuxw1ft'])[1]")).click();
	
}
@AfterMethod
public void tearDown() {
	if (driver !=null) {
		driver.quit();
	}
}

}
