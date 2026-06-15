package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom3;

public class script3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
ChromeOptions options=new ChromeOptions();
driver.get("https://demoqa.com/text-box");

pom3.FullName(driver).sendKeys("Sam");
pom3.Email(driver).sendKeys("Sam123@gmail.com");
pom3.currentAdd(driver).sendKeys("Calicut");
pom3.PermanentAdd(driver).sendKeys("Calicut");
pom3.Submit(driver).submit();

	}

}
