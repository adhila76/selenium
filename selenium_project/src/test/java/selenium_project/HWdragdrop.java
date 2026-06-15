package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HWdragdrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demo.guru99.com/test/drag_drop.html");

WebElement source1=driver.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
WebElement target1=driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
Actions action1=new Actions(driver);
action1.dragAndDrop(source1, target1).perform();
Thread.sleep(2000);

WebElement source2=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
WebElement target2=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
Actions action2=new Actions(driver);
action2.dragAndDrop(source2, target2).perform();
Thread.sleep(2000);

	}

}
