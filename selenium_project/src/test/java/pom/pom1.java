package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom1 {
public static WebElement searchbox(WebDriver driver)
{
	WebElement web =driver.findElement(By.name("q"));
	return web;
}

	public static WebElement button(WebDriver driver)
	{
		WebElement btn=driver.findElement(By.name("btnK"));
		return btn;
	}
}

