package Page_Object;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SliderPage {

	    WebDriver driver;
	    WebDriverWait wait;

	    // Constructor
	    public SliderPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    // Locators
	    private By sliderImage = By.cssSelector("img.nivo-main-image");
	    private By nextBtn = By.cssSelector("a.nivo-nextNav");
	    private By prevBtn = By.cssSelector("a.nivo-prevNav");
	    private By caption = By.cssSelector("div.nivo-caption");

	    // Get current image src
	    public String getCurrentImageSrc() {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(sliderImage))
	                   .getAttribute("src");
	    }

	    // Click Next & wait for change
	    public void clickNextAndWait() {
	        String before = getCurrentImageSrc();

	        driver.findElement(nextBtn).click();

	        wait.until(driver -> {
	            String after = driver.findElement(sliderImage).getAttribute("src");
	            return !after.equals(before);
	        });
	    }

	    // Click Previous & wait
	    public void clickPrevAndWait() {
	        String before = getCurrentImageSrc();

	        driver.findElement(prevBtn).click();

	        wait.until(driver -> {
	            String after = driver.findElement(sliderImage).getAttribute("src");
	            return !after.equals(before);
	        });
	    }

	    // Get caption text
	    public String getCaptionText() {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(caption))
	                   .getText();
	    }

	    // Validate slide change
	    public boolean isSlideChanged(String oldSrc) {
	        return !getCurrentImageSrc().equals(oldSrc);
	    }

		public String getCaptionText1() {
			// TODO Auto-generated method stub
			return null;
		}
	}