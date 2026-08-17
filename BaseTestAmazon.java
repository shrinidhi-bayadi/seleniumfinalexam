package seleniumfinaltest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTestAmazon {

	public static WebDriver driver;
	
	@Parameters("browser")
	@BeforeMethod
	
	public void launchBrowser(@Optional("chrome") String browsername)
	{
		if(browsername.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--start-maximized");
			driver=new ChromeDriver(options);
			
		}
		if(browsername.equalsIgnoreCase("firefox"))
		{
			FirefoxOptions options=new FirefoxOptions();
			options.addArguments("--start-maximized");
			driver=new FirefoxDriver(options);
			
		}
		if(browsername.equalsIgnoreCase("edge"))
		{
			EdgeOptions options=new EdgeOptions();
			options.addArguments("--start-maximized");
			driver=new EdgeDriver(options);
			
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
	}
	
	@AfterMethod
	
	public void quitBrowser()
	{
		driver.quit();
	}
		
}
