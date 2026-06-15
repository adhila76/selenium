package assignment1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class share_wishlist {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver();
		driver.get("http://live.techpanda.org/");
		driver.manage().window().maximize();

		WebElement account1=driver.findElement(By.xpath("(//span[@class='label'])[3]"));
		account1.click();

		WebElement login=driver.findElement(By.xpath("//a[@title='Log In']"));
		login.click();

		WebElement email1=driver.findElement(By.id("email"));
		email1.sendKeys("liamcarl143@gmail.com");

		WebElement password=driver.findElement(By.name("login[password]"));
		password.sendKeys("liamcarl@123");

		WebElement log_in=driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
		log_in.click();

		WebElement TV=driver.findElement(By.xpath("(//a[@class='level0 '])[2]"));
		TV.click();

		WebElement samsung=driver.findElement(By.xpath("(//a[@class='link-wishlist'])[2]"));
		samsung.click();
		
		WebElement sharewishlist=driver.findElement(By.xpath("//span[text()='Share Wishlist']"));
		sharewishlist.click();
		
		WebElement email2=driver.findElement(By.name("emails"));
		email2.sendKeys("liamcarl123@gmail.com");
		
		WebElement message=driver.findElement(By.name("message"));
		message.sendKeys("Hello!");
		
		WebElement share=driver.findElement(By.xpath("//span[text()='Share Wishlist']"));
		share.click();
		
		String mssg=driver.findElement(By.xpath("//span[text()='Your Wishlist has been shared.']")).getText();
		System.out.println(mssg);
		
		Thread.sleep(2000);
		driver.close();
		
	}

}
