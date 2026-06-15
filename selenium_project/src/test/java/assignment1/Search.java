package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import selenium_project.webtable;

public class Search {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver();
		driver.get("http://live.techpanda.org/");
		driver.manage().window().maximize();
		
		WebElement searchfield=driver.findElement(By.name("q"));
		searchfield.sendKeys("Sony Experia");
		
		WebElement search=driver.findElement(By.xpath("//button[@title='Search']"));
		search.click();
		
		String mssg=driver.findElement(By.xpath("//*[@id=\"top\"]/body/div/div/div[2]/div/div[2]/div[2]/div[1]/h1")).getText();
		System.out.println(mssg);
		
		Thread.sleep(2000);
		driver.close();
		
	}

}
