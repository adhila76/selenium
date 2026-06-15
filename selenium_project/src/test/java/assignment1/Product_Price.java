package assignment1;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Product_Price {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

WebElement mobile=driver.findElement(By.xpath("(//a[@class='level0 '])[1]"));
mobile.click();

String ListPrice= driver.findElement(By.xpath("(//span[@class='price'])[1]")).getText();
System.out.println("List Price : "+ListPrice);

WebElement SonyXperia=driver.findElement(By.id("product-collection-image-1"));
SonyXperia.click();

String DetailsPrice=driver.findElement(By.xpath("(//span[@class='price'])[1]")).getText();
System.out.println("Details Price : "+DetailsPrice);

Assert.assertEquals(ListPrice,DetailsPrice);
System.out.println("Price Matched");

Thread.sleep(2000);
driver.close();
	}

}
