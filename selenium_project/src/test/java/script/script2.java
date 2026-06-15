package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom2;

public class script2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V1/");
pom2.userId(driver).sendKeys("mngr662826");
pom2.passWord(driver).sendKeys("enuqusU");
pom2.Login(driver).click();
Thread.sleep(2000);
driver.close();
	}

}
