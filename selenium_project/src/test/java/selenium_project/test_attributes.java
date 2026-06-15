package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class test_attributes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V4/");
String attribute=driver.findElement(By.name("uid")).getAttribute("name");
System.out.println("attribute : "+attribute);
String tagname=driver.findElement(By.name("uid")).getTagName();
System.out.println("tag name : "+tagname);
Thread.sleep(2000);
driver.close();
	}

}
