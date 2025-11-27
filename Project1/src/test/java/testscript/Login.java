package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login extends Base {
	//1. Correct Username and Correct Password
	@Test
	void loginPage() {
		String username="admin";
		String password="admin";
		WebElement firstname=driver.findElement(By.name("username"));
		firstname.sendKeys(username);
		WebElement firstpassword=driver.findElement(By.name("password"));
		firstpassword.sendKeys(password);
		WebElement signin=driver.findElement(By.xpath("//button[text()='Sign In']"));
		signin.click();
		//Assertion for correct validation of login to home page
		WebElement dashboard=driver.findElement(By.xpath("//p[text()='Dashboard']"));
		boolean ishomepagedisplayed=dashboard.isDisplayed();
		Assert.assertTrue(ishomepagedisplayed);
	}
	//2. Incorrect Username and Incorrect Password
	@Test
	void incorrectLogin() {
		String username="saritha";
		String password="saritha";
		WebElement firstname=driver.findElement(By.name("username"));
		firstname.sendKeys(username);
		WebElement firstpassword=driver.findElement(By.name("password"));
		firstpassword.sendKeys(password);
		WebElement signin=driver.findElement(By.xpath("//button[text()='Sign In']"));
		signin.click();	
		WebElement alert1=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']"));
		boolean isalert1displayed=alert1.isDisplayed();
		Assert.assertTrue(isalert1displayed);
	}
	//3. Incorrect Username and Correct Password
	@Test
	void incorrectUserName() {
		String username="trivandrum";
		String password="admin";
		WebElement firstname=driver.findElement(By.name("username"));
		firstname.sendKeys(username);
		WebElement firstpassword=driver.findElement(By.name("password"));
		firstpassword.sendKeys(password);
		WebElement signin=driver.findElement(By.xpath("//button[text()='Sign In']"));
		signin.click();
		WebElement alert2=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']"));
		boolean isalert2displayed=alert2.isDisplayed();
		Assert.assertTrue(isalert2displayed);
	}
	//4. Correct Username and Incorrect Password
	@Test
	void incorrectPassword() {
		String username="admin";
		String password="obsqura";
		WebElement firstname=driver.findElement(By.name("username"));
		firstname.sendKeys(username);
		WebElement firstpassword=driver.findElement(By.name("password"));
		firstpassword.sendKeys(password);
		WebElement signin=driver.findElement(By.xpath("//button[text()='Sign In']"));
		signin.click();
		WebElement alert3=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']"));
		boolean isalert3displayed=alert3.isDisplayed();
		Assert.assertTrue(isalert3displayed);
	}
}
