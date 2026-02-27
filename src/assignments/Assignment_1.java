package assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {

	WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		//first checkbox is checked
		driver.findElement(By.id("checkBoxOption1")).click();
		checkSelected(By.id("checkBoxOption1"), driver);

		//first checkbox is unchecked.
		driver.findElement(By.id("checkBoxOption1")).click();
		checkSelected(By.id("checkBoxOption1"), driver);

		//2. count of checkbox in page
		int countCheckbox = driver.findElements(By.cssSelector("[type=Checkbox]")).size();
		System.out.println("Total number of checkbox in page are : "+ countCheckbox);
		System.out.println("count of checkbox : "+ countCheckbox);
		System.out.println("count of checkbox : "+ countCheckbox);
		System.out.println("count of checkbox : "+ countCheckbox);
		System.out.println("count of checkbox : "+ countCheckbox);
		
		driver.close();
		
	}

	public static void checkSelected(By locator, WebDriver driver) {

		if (driver.findElement(locator).isSelected()) {

			System.out.println("Checkbox is selected");
		} else {
			System.out.println("Checkbox is not selected");
		}

	}

}
