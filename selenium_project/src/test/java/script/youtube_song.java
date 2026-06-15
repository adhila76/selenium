package script;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Songs_search.song;
import io.github.bonigarcia.wdm.WebDriverManager;

public class youtube_song {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.youtube.com/");
driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
song.searchsong(driver);
	}

}
