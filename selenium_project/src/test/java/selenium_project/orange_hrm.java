package selenium_project;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class orange_hrm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();

driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(50,TimeUnit.SECONDS);

//login
driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
WebElement login=driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']"));
login.click();

//PIM
WebElement pim=driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[2]"));
pim.click();
Thread.sleep(2000);

WebElement addemp=driver.findElement(By.xpath("//i[@class='oxd-icon bi-plus oxd-button-icon']"));
addemp.click();

driver.findElement(By.name("firstName")).sendKeys("Max");
Thread.sleep(2000);

driver.findElement(By.name("middleName")).sendKeys("Edward");
Thread.sleep(2000);

driver.findElement(By.name("lastName")).sendKeys("Parker");
Thread.sleep(2000);

WebElement empid=driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
empid.sendKeys("1002");
Thread.sleep(2000);

WebElement save1=driver.findElement(By.xpath("//button[@type='submit']"));
save1.click();

//admin
WebElement admin=driver.findElement(By.xpath("(//a[@class='oxd-main-menu-item'])[1]"));
admin.click();
Thread.sleep(2000);

WebElement adduser=driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']"));
adduser.click();
Thread.sleep(2000);

Select userrole=new Select(driver.findElement(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(1) > div > div:nth-child(2) > div > div > div.oxd-select-text--after > i")));
userrole.selectByVisibleText("Admin");
Thread.sleep(2000);

Select userstatus=new Select(driver.findElement(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(3) > div > div:nth-child(2) > div > div > div.oxd-select-text--after > i")));
userstatus.selectByVisibleText("Enabled");
Thread.sleep(2000);

WebElement employeename=driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
employeename.sendKeys("Max Edward Parker");
Thread.sleep(2000);

WebElement username2=driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
username2.sendKeys("Max");
Thread.sleep(2000);

WebElement password2=driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[3]"));
password2.sendKeys("m@X!z#4");
Thread.sleep(2000);

WebElement confirm=driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[4]"));
confirm.sendKeys("m@X!z#4");
Thread.sleep(2000);

WebElement save2=driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']"));
save2.click();
	}

}
