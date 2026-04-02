package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_Page extends Base_Page {

	public Login_Page(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "username")
	private WebElement user_name;

	@FindBy(xpath="//input[@placeholder='Enter your password']")
	private WebElement pw;

	@FindBy(xpath = "//span[text()='Sign in']")
	private WebElement signin_bn;

	public void fill_username(String username) {
		user_name.sendKeys(username);
	}

	public void fill_password(String password) {
		pw.sendKeys(password);
	}

	public void click_submit() {
		signin_bn.click();
	}

}
