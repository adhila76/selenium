package script;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom1;

public class script {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.google.com/");
pom1.searchbox(driver).sendKeys("flowers");
driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
pom1.button(driver).click();
Thread.sleep(50000);
driver.close();
	}

}
