package assignment1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Quantity_updation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();

WebElement add =driver.findElement(By.xpath("(//span[text()='Add to Cart'])[1]"));
add.click();

WebElement edit=driver.findElement(By.xpath("(//a[@title='Edit item parameters'])[2]"));
edit.click();

WebElement qtyclr=driver.findElement(By.name("qty"));
qtyclr.clear();

WebElement quantity=driver.findElement(By.id("qty"));
quantity.sendKeys("2");

WebElement update=driver.findElement(By.xpath("//span[text()='Update Cart']"));
update.click();

Thread.sleep(2000);

driver.close();


	}

}
