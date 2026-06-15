package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class context_click {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/buttons");

Actions act=new Actions(driver);

WebElement doubleclick= driver.findElement(By.id("doubleClickBtn"));
act.doubleClick(doubleclick).perform();

WebElement rightClick=driver.findElement(By.id("rightClickBtn"));
act.contextClick(rightClick).perform();

WebElement normalclick=driver.findElement(By.xpath("(//button[@class='btn btn-primary'])[3]"));
normalclick.click();
	}

}
