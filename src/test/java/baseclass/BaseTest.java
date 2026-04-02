package baseclass;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import pages.Login_Page;

public class BaseTest {

	public WebDriver driver;
	public Properties prop;

	@BeforeClass
	@Parameters("browser")
	public void setup(String browser) throws IOException {
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		FileReader filepath = new FileReader("./src/test/resources/config.properties");
		prop = new Properties();
		prop.load(filepath);
		driver.get(prop.getProperty("url"));
	}

	@AfterClass
	public void teardown() {
		driver.quit();
	}

	
	public String capturescreen(String tname) {
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date date=new Date();
		String timestamp=sdf.format(date);
		String targetfilepath=System.getProperty("user.dir")+ "//screenshot//" + tname + "-" + timestamp + ".png";
		File Targetfile=new File(targetfilepath);
		sourcefile.renameTo(Targetfile);
		
		return targetfilepath;
		
		
		
	}
	
	public void WaitForElement(By locator) {
		WebDriverWait  wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		}
	
	
	public void login_user(String user_name,String password) {
	Login_Page LP=new Login_Page(driver);
	LP.fill_username(prop.getProperty(user_name));
	WebDriverWait  wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
	LP.fill_password(prop.getProperty(password));
	LP.click_submit();
	}
	
	
	
}
