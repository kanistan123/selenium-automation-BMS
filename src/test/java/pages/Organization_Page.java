package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Organization_Page extends Base_Page {

	public Organization_Page(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//button[text()='Create Organization']")
	private WebElement creation_bn;

	@FindBy(id = "name")
	private WebElement org_name;

	@FindBy(id = "email")
	private WebElement Admin_email;

	@FindBy(id = "phone")
	private WebElement cont_num;

	@FindBy(id = "file")
	private WebElement org_logo;

	@FindBy(xpath = "//span[text()='Submit']")
	private WebElement submit_bn;

	public void click_create_bn() {
		creation_bn.click();
	}

	public void fill_Org_details(String name, String email, String num) {
		org_name.sendKeys(name);
		Admin_email.sendKeys(email);
		cont_num.sendKeys(num);
	}

	public void send_org_logo(String file) {
		org_logo.sendKeys(file);
	}

	public void click_submit_bn() {
		submit_bn.click();
	}
}
