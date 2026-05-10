package Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Why_POM {
 public static void main(String args[]) {
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://www.google.com/");
 WebElement ele1 = driver.findElement(By.name("q"));
 driver.navigate().refresh();
 ele1.sendKeys("abc");
 driver.close();
 }
}
// to avoid staleElement reference Exception POM model
//In POM we are stroing webelements pagewise
//Bcz of this we can easliy we can maintane webelement and also we can update.
//