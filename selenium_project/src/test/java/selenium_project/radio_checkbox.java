package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class radio_checkbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/test/radio");
WebElement radio1=driver.findElement(By.id("vfb-7-1"));
WebElement radio2=driver.findElement(By.id("vfb-7-2"));
radio1.click();
System.out.println("option 1 is selected");
radio2.click();
System.out.println("option 2 is selected");
WebElement checkbox1=driver.findElement(By.id("vfb-6-0"));
WebElement checkbox2=driver.findElement(By.id("vfb-6-1"));
checkbox1.click();
if (checkbox1.isSelected())
{System.out.println("checkbox 1 is selected");

}
else
	{System.out.println("checkbox is not selected");
	}

	}}
