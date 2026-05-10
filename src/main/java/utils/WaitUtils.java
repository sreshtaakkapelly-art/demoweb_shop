package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	    public static void waitForImageChange(WebDriver driver, By locator, String oldValue) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(d -> {
	            String newValue = d.findElement(locator).getAttribute("src");
	            return !newValue.equals(oldValue);
	        });
	    }
	}
