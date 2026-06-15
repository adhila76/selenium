package selenium_project;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class logo_gettext {

@Test
public void logotest() throws InterruptedException {{
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.saucedemo.com/");
driver.findElement(By.name("user-name")).sendKeys("standard_user");
driver.findElement(By.name("password")).sendKeys("secret_sauce");
driver.findElement(By.name("login-button")).click();

String actualtext=driver.findElement(By.xpath("//div[@class='app_logo']")).getText();

Assert.assertEquals(actualtext,"Swag Labs" );
System.out.println("Matched");

Thread.sleep(2000);
driver.close();

	}
}
}
