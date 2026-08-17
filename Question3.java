package seleniumfinaltest;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
 * Open AMazon->Add two products. Remove one. 
 * Verify only one remains.  Write using TestNG push your code to your repo.
 */
public class Question3 extends BaseTestAmazon{
	@Test
	
	public void addTwoProducts() throws InterruptedException
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		SoftAssert s1=new SoftAssert();
		//search for Shoes
		WebElement search=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
		search.sendKeys("Shoes"+Keys.ENTER);
		
		WebElement firstshoe=
				
				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result']/descendant::a[@class='a-link-normal s-no-outline'])[1]")));
		firstshoe.click();
		
		//switch to child window
		
		Set<String> bid=driver.getWindowHandles();
		
		Iterator<String> i=bid.iterator();
		String pid=i.next();
		String cid=i.next();
		driver.switchTo().window(cid);
		
		WebElement addtocart=wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
		
		addtocart.click();
driver.close();
		
		driver.switchTo().window(pid);
		
		//search for 2nd product dress
		WebElement search1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
		search1.clear();
		Thread.sleep(2000);
		search1.sendKeys("Dress"+Keys.ENTER);
		
		WebElement firstdress=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-component-type='s-search-result']/descendant::a[@class='a-link-normal s-no-outline'])[1]")));
		
		firstdress.click();
		
		//switch to childwindow
Set<String> bid1=driver.getWindowHandles();
		
		Iterator<String> i1=bid1.iterator();
		String pid1=i1.next();
		String cid1=i1.next();
		driver.switchTo().window(cid1);
		
WebElement addtocart1=wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
		
		addtocart1.click();
		
		//view cart
		WebElement cart=wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-cart")));
		cart.click();
		
		//delete one item
		WebElement deleteone=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value='Delete'])[1]")));
		
		deleteone.click();
		Thread.sleep(3000); //just to show that item deleted
		WebElement subtotaltext=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@id='sc-subtotal-label-activecart']")));
		
		//verify only one item present in cart by subtotal text
		
		String actual=subtotaltext.getText().trim();
		System.out.println(actual);
		s1.assertEquals(actual, "Subtotal (1 item):","sorry one item assertion failed");
		s1.assertAll();
		
		
		
		
	}

	
}
