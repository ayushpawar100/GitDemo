package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		driver.findElement(By.cssSelector(".form-group input[name='name']")).sendKeys("ayush");
		driver.findElement(By.name("email")).sendKeys("ayush12@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("12345");
		
		driver.findElement(By.id("exampleCheck1")).click();
		
		WebElement element = driver.findElement(By.id("exampleFormControlSelect1"));
		Select select = new Select(element);
		
		select.selectByVisibleText("Male");
		
		driver.findElement(By.id("inlineRadio1")).click();
		
		driver.findElement(By.name("bday")).sendKeys("01-01-2026");
		
		driver.findElement(By.cssSelector("input[value='Submit']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("div[class='alert alert-success alert-dismissible']")).getText());

	}

}
