package firstProject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");

		// 1. count of rows
		System.out.println(driver.findElements(By.xpath("//table[@class='table-display']//th[1] | //table[@class='table-display']//td[1]")).size());

		// 2. count of columns
		System.out.println(driver.findElements(By.xpath("//table[@class='table-display']//th")).size());

		// 3. print second row of table
		System.out.println(driver.findElement(By.xpath("//table[@class='table-display']//tr[3]")).getText());

	}
}