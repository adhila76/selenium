package selenium_project;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyboardevent_usingactions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demoqa.com/text-box");
Actions actions=new Actions(driver);
WebElement fullname=driver.findElement(By.id("userName"));
fullname.sendKeys("Mr.Peter Haynes");
WebElement email=driver.findElement(By.id("userEmail"));
email.sendKeys("PeterHaynes@toolsqa.com");
WebElement currentaddress=driver.findElement(By.id("currentAddress"));
currentaddress.sendKeys("43 school lane london");

actions.keyDown(Keys.CONTROL);
actions.sendKeys("a");
actions.keyUp(Keys.CONTROL);
actions.build().perform();

actions.keyDown(Keys.CONTROL);
actions.sendKeys("c");
actions.keyUp(Keys.CONTROL);
actions.build().perform();

actions.sendKeys(Keys.TAB);
actions.build().perform();

actions.keyDown(Keys.CONTROL);
actions.sendKeys("v");
actions.keyUp(Keys.CONTROL);
actions.build().perform();

WebElement permanentaddress=driver.findElement(By.id("permanentAddress"));
assertEquals(currentaddress.getAttribute("value"),permanentaddress.getAttribute("value"));
	}

	private static void assertEquals(String attribute, String attribute2) {
		// TODO Auto-generated method stub
		
	}

}
