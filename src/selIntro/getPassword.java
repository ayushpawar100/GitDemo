package selIntro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class getPassword {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String name = "rahul";
		System.setProperty("webdriver.chrome.driver",
				"F:\\Selenium-Udemy\\driver\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	
		String password = getPassword_from_string(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");

		
		// fill login detail
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.cssSelector("input[placeholder*='Pass']")).sendKeys(password);
		
		driver.findElement(By.className("signInBtn")).click();
		
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		
		Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(), "Hello "+name+",");
		
		//driver.findElement(By.xpath("//*[text()='Log Out']")).click();
		
		//driver.close();

	}

	public static String getPassword_from_string(WebDriver driver) throws InterruptedException {
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		//forget password
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Reset Login']")).click();
		
		String passwordText = driver.findElement(By.cssSelector("form p")).getText();
		
		String[] passwordArray = passwordText.split("'");
		
		String password1 = passwordArray[1];
		//String password2 = passwordArray[1].split("'")[0];
		
		//System.out.println(password1+"..."+password2);
		
		return password1;
		
		
		
		
	}
	
}
