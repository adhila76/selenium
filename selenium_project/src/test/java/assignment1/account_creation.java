package assignment1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class account_creation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.firefoxdriver().setup();
WebDriver driver=new FirefoxDriver();
driver.get("http://live.techpanda.org/");
driver.manage().window().maximize();

WebElement account=driver.findElement(By.xpath("(//span[@class='label'])[3]"));
account.click();

WebElement myaccount=driver.findElement(By.xpath("(//a[@title='My Account'])[1]"));
myaccount.click();

WebElement createaccount=driver.findElement(By.xpath("//a[@title='Create an Account']"));
createaccount.click();

WebElement firstname=driver.findElement(By.id("firstname"));
firstname.sendKeys("Liam");

WebElement middlename=driver.findElement(By.id("middlename"));
middlename.sendKeys("james");

WebElement lastname=driver.findElement(By.id("lastname"));
lastname.sendKeys("carl");

WebElement email=driver.findElement(By.id("email_address"));
email.sendKeys("liamcarl143@gmail.com");

WebElement password=driver.findElement(By.id("password"));
password.sendKeys("liamcarl@123");

WebElement confirmpassword=driver.findElement(By.id("confirmation"));
confirmpassword.sendKeys("liamcarl@123");
driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);
WebElement register=driver.findElement(By.xpath("//span[text()='Register']"));
register.click();

//WebElement sendanyway=driver.findElement(By.xpath("//*[@id=\"proceed-button\"]"));
//sendanyway.click();

String mssg=driver.findElement(By.xpath("//span[text()='Thank you for registering with Main Website Store.']")).getText();
System.out.println("Message : "+mssg);

Thread.sleep(2000);
driver.close();
	}

}
