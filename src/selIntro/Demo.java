package selIntro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver",
				"F:\\Selenium-Udemy\\driver\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		//Login
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("jafdsk");
		driver.findElement(By.className("signInBtn")).click();
		
		//incorrect message
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		//forget password
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		//fill details and reset
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Rahul");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("rahul@ahd.com");
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("74156569465");
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		//incorrect message
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		
		//back to login page
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		
		//fill login detail
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys("rahulshettyacademy");
		
		//custom timer not recommended
		Thread.sleep(1000);
		
		//tik the check box and click signin
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
		//close the window
		driver.close();
		
		
	}

}
