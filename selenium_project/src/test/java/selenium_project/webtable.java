package selenium_project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
WebDriver driver=new ChromeDriver();
driver.get("C:/Users/acer/OneDrive/Desktop/webtable.html");

List<WebElement>allrows=driver.findElements(By.xpath("//tr"));
int totalrows=allrows.size();
System.out.println("Total number of rows present in the table is : "+totalrows);

List<WebElement>allcolumns=driver.findElements(By.xpath("//th"));
int totalcolumns=allcolumns.size();
System.out.println("Total number of columns present in the table is : "+totalcolumns);

List<WebElement>allcells=driver.findElements(By.xpath("//th|//td"));
int totalcells=allcells.size();
System.out.println("Total number of cells present in the table is : "+totalcells);


int sum=0;
int countnumbervalue=0;
for (WebElement cell : allcells) {
	String cellvalue=cell.getText();
	try {
		int number=Integer.parseInt(cellvalue);
		System.out.println(""+number);
		countnumbervalue++;
		sum=sum+number;
	}
	catch(Exception e) {
	}
	}
	System.out.println("Total count of numeric values : "+countnumbervalue);
	System.out.println("Total sum of all numeric values is : "+sum);
}


	}


