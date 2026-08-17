package seleniumfinaltest;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
 * Open Amazon->Search Laptop. Select HP brand. Select 4 Stars & Above.
 *  Verify every displayed product belongs to HP. Write using TestNG push your code to your any new created repo.
 */
public class Question1 extends BaseTestAmazon{
	
@Test

public void laptopSearch() throws InterruptedException
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	SoftAssert s1=new SoftAssert();
	
	//search for Laptop
	WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
	search.sendKeys("Laptop"+Keys.ENTER);
	
	//click HP
	WebElement hp=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='brandsRefinements']/descendant::span[text()='HP']/preceding-sibling::div//i")));

hp.click();

Thread.sleep(3000); //just to show that it is clicking hp

//click on 4 star and above review
WebElement review=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='reviewsRefinements']//a[@aria-label='Apply the filter 4 Stars & Up to narrow results']")));
review.click();
Thread.sleep(3000); //just to show that it is clicking 4 start and up review

//Verify every displayed product belongs to HP

List<WebElement> heading=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@data-cy='title-recipe']//h2/span")));

int count=heading.size();
System.out.println("number of products-->"+count);

for(int i=0;i<count;i++)
{
	String text=heading.get(i).getText();
	System.out.println(text);
	s1.assertTrue(text.contains("HP"),"sorry not HP product");
}
s1.assertAll();
}
}
