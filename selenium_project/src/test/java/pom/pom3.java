package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom3 {
public static WebElement FullName(WebDriver driver)
{
	WebElement fullname=driver.findElement(By.id("userName"));
	return fullname;
}
public static WebElement Email(WebDriver driver)
{
	WebElement email=driver.findElement(By.id("userEmail"));
	return email;
}
public static WebElement currentAdd(WebDriver driver)
{
	WebElement crrntadd=driver.findElement(By.id("currentAddress"));
	return crrntadd;
}
public static WebElement PermanentAdd(WebDriver driver)
{
	WebElement prmntadd=driver.findElement(By.id("permanentAddress"));
	return prmntadd;
}
public static WebElement Submit(WebDriver driver)
{
	WebElement submit=driver.findElement(By.id("submit"));
	return submit;
}

}
