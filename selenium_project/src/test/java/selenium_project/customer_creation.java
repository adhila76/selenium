package selenium_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class customer_creation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("https://demo.guru99.com/V4/");
driver.findElement(By.name("uid")).sendKeys("mngr661707");
driver.findElement(By.name("password")).sendKeys("revAgAz");
driver.findElement(By.name("btnLogin")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//a[text()='New Customer']")).click();
Thread.sleep(1000);
driver.findElement(By.name("name")).sendKeys("Anna");
Thread.sleep(1000);
driver.findElement(By.xpath("//input[@value='f']")).click();
Thread.sleep(1000);
driver.findElement(By.name("dob")).sendKeys("09-05-2005");
Thread.sleep(1000);
driver.findElement(By.name("addr")).sendKeys("Annaahs");
Thread.sleep(1000);
driver.findElement(By.name("city")).sendKeys("Calicut");
Thread.sleep(1000);
driver.findElement(By.name("state")).sendKeys("Kerala");
Thread.sleep(1000);
driver.findElement(By.name("pinno")).sendKeys("673305");
Thread.sleep(1000);
driver.findElement(By.name("telephoneno")).sendKeys("9876543245");
Thread.sleep(1000);
driver.findElement(By.name("emailid")).sendKeys("anna@gmail.com");
Thread.sleep(1000);
driver.findElement(By.name("password")).sendKeys("anna123");
Thread.sleep(1000);
driver.findElement(By.name("sub")).click();
Thread.sleep(2000);


	}

}
