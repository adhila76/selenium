package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class techpanda_assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver =new ChromeDriver();
driver.get("https://live.techpanda.org/");
driver.manage().window().maximize();

String title1=driver.getTitle();
System.out.println("The title of the home page is : "+title1);

driver.findElement(By.xpath("(//a[@class='level0 '])[1]")).click();

String title2=driver.getTitle();
System.out.println("Title of mobile list page is : "+title2);

Select dropdown =new Select(driver.findElement(By.cssSelector("body > div > div > div.main-container.col3-layout > div > div.col-wrapper > div.col-main > div.category-products > div.toolbar > div.sorter > div > select")));
dropdown.selectByVisibleText("Name");



	}

}
