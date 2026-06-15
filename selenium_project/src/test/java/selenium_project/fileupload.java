package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fileupload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/upload");
String filepath="C:\\Users\\acer\\Downloads\\Note3.pptx";
driver.findElement(By.id("file-upload")).sendKeys(filepath);
driver.findElement(By.id("file-submit")).click();
String text=driver.findElement(By.tagName("h3")).getText();
System.out.println("Upload status : "+text);
driver.close();

	}

}
