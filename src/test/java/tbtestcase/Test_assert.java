package tbtestcase;


import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Test_assert extends Test_Base {
	@Test
	 void about() {
			driver.findElement(By.linkText("About")).click();
}
}