package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom2 {
public static WebElement userId(WebDriver driver) {
	WebElement usrid=driver.findElement(By.name("uid"));
	return usrid;
}
public static WebElement passWord(WebDriver driver) {
	WebElement password=driver.findElement(By.name("password"));
	return password;
}
public static WebElement Login(WebDriver driver){
	WebElement login=driver.findElement(By.name("btnLogin"));
	return login;
}
}
