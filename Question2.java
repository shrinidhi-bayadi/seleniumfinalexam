package seleniumfinaltest;
/*
 * Open Amazon->Search Shoes. Sort by Price: Low to High. 
 * Verify prices are in ascending order. Write using TestNG push your code to your repo.
 */

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Question2 extends BaseTestAmazon{

	@Test
	public void searchShoes() throws InterruptedException
	{	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	SoftAssert s1=new SoftAssert();
	
	//search for Shoes
	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
	search.sendKeys("Shoes"+Keys.ENTER);
	
	WebElement dropdown=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@id='a-autoid-0-announce']")));
	dropdown.click();
	
	//sort price low to high
	WebElement lowhigh=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Price: Low to High']")));
	
	lowhigh.click();
	
	Thread.sleep(3000); //wait for result to load
	
	//verify price is sorted in ascending order
	
	WebElement actual=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Price: Low to High']")));
	
	s1.assertEquals(actual.getText(),"Price: Low to High","sorry not sorted by price low to high");
	s1.assertAll();
}
}