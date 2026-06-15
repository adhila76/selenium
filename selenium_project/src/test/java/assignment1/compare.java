package assignment1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class compare {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

String parentwindowhandle=driver.getWindowHandle();

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();

WebElement SonyExperia=driver.findElement(By.xpath("(//a[@class='link-compare'])[1]"));
SonyExperia.click();

WebElement Iphone=driver.findElement(By.xpath("(//a[@class='link-compare'])[2]"));
Iphone.click();

WebElement compare=driver.findElement(By.xpath("//span[text()='Compare']"));
compare.click();

Set<String>windowhandles=driver.getWindowHandles();
Iterator<String> iterator=windowhandles.iterator();
while (iterator.hasNext()) {
	String childwindow=iterator.next();
	if(!parentwindowhandle.equals(childwindow)) 
	{
driver.switchTo().window(childwindow);
String sonyText=driver.findElement(By.xpath("//*[@id=\"product_comparison\"]/tbody[2]/tr[1]/td[1]/div")).getText();
System.out.println("Sony Experia : "+sonyText);

String iphoneText=driver.findElement(By.xpath("//*[@id=\"product_comparison\"]/tbody[2]/tr[2]/td[2]/div")).getText();
System.out.println("Iphone : "+iphoneText);
	}}

driver.switchTo().window(parentwindowhandle);

	}

}
