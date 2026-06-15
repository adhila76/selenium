package selenium_project;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://www.google.com/?zx=1778737310424");
TakesScreenshot ts=(TakesScreenshot)driver;
File srcFile=ts.getScreenshotAs(OutputType.FILE);
 File destFile=new File("C:\\Users\\acer\\OneDrive\\Pictures\\trial.png");
 Files.copy(srcFile.toPath(), destFile.toPath());
 driver.close();
 		
	}

}
