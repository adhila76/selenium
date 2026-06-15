package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Mobile_navigation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();
System.out.println("Navigated to Mobile Page");
Thread.sleep(2000);
driver.close();
	}

}
