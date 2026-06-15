package selenium_project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class get_title {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V4/");
String title=driver.getTitle();
System.out.println("the title of the page is "+title);
String currenturl=driver.getCurrentUrl();
System.out.println("current url is "+currenturl);
String pagesource=driver.getPageSource();
System.out.println("page sourcecode is "+pagesource);
Thread.sleep(2000);
driver.close();
	}

}
