package testng_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class multiple_url_test {
WebDriver driver;
@Test
public void test1() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
 driver=new ChromeDriver();
	driver.get("https://www.google.com/?zx=1778737310424");
	Thread.sleep(3000);
	driver.close();
}
@Test
public void test2() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
 driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/V4/");
	String title=driver.getTitle();
	System.out.println("the title of the page is "+title);
	String currenturl=driver.getCurrentUrl();
	System.out.println("current url is "+currenturl);
	String pagesource=driver.getPageSource();
	System.out.println("page sourcecode is "+pagesource);
	Thread.sleep(2000);
	driver.close();
}
@Test
public void test3() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	 driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/V4/");
	org.openqa.selenium.Dimension dimen=driver.findElement(By.name("uid")).getSize();
	System.out.println("height= "+dimen.height);
	System.out.println("width= "+dimen.width);
	Thread.sleep(2000);
	driver.close();
}
@Test
public void test4() throws InterruptedException {
	WebDriverManager.chromedriver().setup();
	 driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//input[@id='login-button']")).click();
	Thread.sleep(3000);
	driver.close();
}
}
