package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Empty_Cart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.firefoxdriver().setup();
WebDriver driver=new FirefoxDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();

WebElement add =driver.findElement(By.xpath("(//span[text()='Add to Cart'])[1]"));
add.click();

WebElement empty =driver.findElement(By.xpath("//span[text()='Empty Cart']"));
empty.click();

String message=driver.findElement(By.xpath("//h1[text()='Shopping Cart is Empty']")).getText();
System.out.println(message);

Thread.sleep(2000);
driver.close();

	}

}
