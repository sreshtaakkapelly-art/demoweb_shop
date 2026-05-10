package tbtestcase;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;


public class test_assert1 extends Test_Base{
	@Test
void search() {
	
	driver.findElement(By.name("q")).sendKeys("Books",Keys.ENTER);	
	//Assert.assertEquals(driver.getTitle(), "Books - Google Search");
	Assert.assertEquals(driver.getTitle(), "Books - Google Search");
}
	@Test
	void img() {
		driver.findElement(By.xpath("//a[text()='Images']")).click();
		
		if(driver.getTitle().contains("Images")) {
			System.out.println("test pass");
		}
		else {
			System.out.println("Test Fail");
		}
		driver.close();
	}

}

