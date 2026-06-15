package selenium_project;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class multiple_windowhandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://omayo.blogspot.com/");
driver.manage().window().maximize();
String parentwindowhandle=driver.getWindowHandle();
System.out.println("parent window's handle--> "+parentwindowhandle);
WebElement clickelement=driver.findElement(By.xpath("//a[text()='Open a popup window']"));
clickelement.click();
Set<String>windowhandles=driver.getWindowHandles();
Iterator<String> iterator=windowhandles.iterator();
while (iterator.hasNext()) {
	String childwindow=iterator.next();
	if(!parentwindowhandle.equals(childwindow)) 
	{
		driver.switchTo().window(childwindow);
		System.out.println("child window title : "+driver.getTitle());
	
		driver.close();
	}
}
driver.switchTo().window(parentwindowhandle);

	}

}
