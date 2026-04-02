package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import baseclass.BaseTest;
import pages.Login_Page;

public class logintest extends BaseTest{

	@Test
	public void TC_001() throws InterruptedException {
		Login_Page LP=new Login_Page(driver);
		LP.fill_username(prop.getProperty("username1"));
		WebDriverWait  wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
		LP.fill_password(prop.getProperty("password1"));
		LP.click_submit();
		
	}
	
	
	
	
	
}
