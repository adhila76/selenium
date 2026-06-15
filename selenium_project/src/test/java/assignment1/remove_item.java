package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class remove_item {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();

WebElement add =driver.findElement(By.xpath("(//span[text()='Add to Cart'])[1]"));
add.click();

WebElement remove=driver.findElement(By.xpath("(//a[@title='Remove Item'])[2]"));
remove.click();

String message=driver.findElement(By.xpath("//h1[text()='Shopping Cart is Empty']")).getText();
System.out.println(message);

Thread.sleep(2000);
driver.close();

		
	}

}
