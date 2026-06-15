package Songs_search;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pom.pom4;

public class song {

public static void searchsong(WebDriver driver) {
pom4.Search(driver).sendKeys("Amsham");

pom4.Button(driver).click();

pom4.thumbnail(driver).click();
	}

}
