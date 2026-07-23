package firstProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class first {

	public static void main(String[] args) throws InterruptedException {
		// System.setProperty("webdriver.chrome.driver","/Users/ahmedbegovic/Downloads/SeleniumCourses/chromedriver");
		// WebDriver driver = new FirefoxDriver(); --> geckodriver
		// WebDriver driver = new EdgeDriver(); --> msddgedriver
		
		// driver.navigate().to("https://www.google.com/");
		// driver.navigate().back();
		// driver.navigate().forward();

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/locatorspractice");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		driver.findElement(By.id("inputUsername")).sendKeys("ahmed");
	    driver.findElement(By.name("inputPassword")).sendKeys("hello123");
	    driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("ahmed");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("bego@email.com");
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("testData@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("01212121212");
		driver.findElement(By.xpath("//button[@class='reset-pwd-btn']")).click(); // driver.findElement(By.className(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.xpath("//p[@class='infoMsg']")).getText());
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy"); //regular expression used
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click(); //regular expression used
			
		//driver.close();
	}
}
