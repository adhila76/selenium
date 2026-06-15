package selenium_project;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyboard_mouse_operator {

	public static void main(String[] args) throws AWTException, InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.navigate().to("https://omayo.blogspot.com/");
driver.manage().window().maximize();
Robot r=new Robot();
r.mouseMove(300, 500);
r.keyPress(KeyEvent.VK_ALT);
r.keyPress(KeyEvent.VK_F);
r.keyRelease(KeyEvent.VK_F);
r.keyRelease(KeyEvent.VK_ALT);
Thread.sleep(3000);
r.keyPress(KeyEvent.VK_ALT);
r.keyPress(KeyEvent.VK_W);
r.keyRelease(KeyEvent.VK_W);
r.keyRelease(KeyEvent.VK_ALT);
Thread.sleep(3000);
driver.close();
	}

}
