package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom4 {
public static WebElement Search(WebDriver driver) {
	WebElement search=driver.findElement(By.name("search_query"));
	return search;
}
public static WebElement Button(WebDriver driver) {
	WebElement btn=driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']"));
	return btn;
}
public static WebElement thumbnail(WebDriver driver) {
	WebElement thumbNi=driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
	return thumbNi;
}
}
