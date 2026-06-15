package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dimention {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V4/");
org.openqa.selenium.Dimension dimen=driver.findElement(By.name("uid")).getSize();
System.out.println("height= "+dimen.height);
System.out.println("width= "+dimen.width);
Thread.sleep(2000);
driver.close();
	}

}
