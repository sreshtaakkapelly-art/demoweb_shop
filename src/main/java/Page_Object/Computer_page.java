package Page_Object;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Computer_page {
	WebDriver driver;
	 public Computer_page(WebDriver driver) {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
		 
	 }
	    @FindBy(linkText = "Computers")
		private WebElement computer_link;
	    
	    @FindBy(linkText = "Desktops")
		private WebElement desktops_link;
	    
	    @FindBy(id = "products-orderby")
		private WebElement sortby_dropdown;
	    
	    @FindBy(id = "products-pagesize")
		private WebElement display_dropdown;
	    
	    @FindBy(id = "products-viewmode")
	    private WebElement view_dropdown;
	    
	    @FindBy(id = "dialog-notifications-success")
	   private WebElement scroll_down;
	    
	    @FindBy(xpath = "//input[@value='Add to cart']")
	    private WebElement addtocartbutton;
	    
	    @FindBy(xpath = "//input[@value='65']")
	    private WebElement processorrdbtn;
	    
	    @FindBy(xpath = "//input[@value='91']")
	    private WebElement ramrdbtn;
	    
	    @FindBy(xpath = "//input[@value='57']")
	    private WebElement hddrdbtn;
	    
	    @FindBy(xpath = "//input[@value='93']")
	    private WebElement imagecheckbox;
	    
	    @FindBy(xpath = "//input[@value='94']")
	    private WebElement officesuitecheckbox;
	    
	    @FindBy(xpath = "//input[@value='95']")
	    private WebElement otherofficesuitecheckbox;
	    
	    @FindBy(id = "addtocart_72_EnteredQuantity")
	    private WebElement quantity;
	    
	    @FindBy(id = "add-to-cart-button-72")
	    private WebElement add_to_cart;
	    
	    public void hovertheMouse() {
	    	Actions act = new Actions(driver);
	        act.moveToElement(computer_link).perform();
	     }
	    
	    public void clickOnDesktops() {
	        Actions act = new Actions(driver);
	        act.moveToElement(computer_link)
	           .moveToElement(desktops_link)
	           .click()
	           .perform();
	    }
	    public void selectsortby(String optionText) {
	        Select select = new Select(sortby_dropdown);
	        select.selectByVisibleText(optionText);
	    }
	    public void selectdisplay(String optionText) {
	        Select select = new Select(display_dropdown);
	        select.selectByVisibleText(optionText);
	    }
	    public void selectview(String optionText) {
	        Select select = new Select(view_dropdown);
	        select.selectByVisibleText(optionText);
	    }
	    public void click_add_to_cart() {
	    	addtocartbutton.click();
	    	
	    }
	    
	    public void select_processor_rdbtn() {
	    	processorrdbtn.click();
	    	
	    }
	    public void select_ram_rdbtn() {
	    	ramrdbtn.click();
	    }
	    	 public void select_hdd_rdbtn() {
	    	hddrdbtn.click();
	    }
	    	 
	    	 public void select_image_checkbox() {
	 	    	imagecheckbox.click();
	 	    }
	    	 
	    	 public void select_officesuite_checkbox() {
	    		 officesuitecheckbox.click();
		 	    }
	    
	    	 public void select_otherofficesuite_checkbox() {
	    		 otherofficesuitecheckbox.click();
		 	    }
	    
	    	 public void enterthequantity(String qty) {
	    		 quantity.clear();
	    		 quantity.sendKeys(qty);
		 	    }
	    	 public void click_add_to_cart1() {
	 	    	add_to_cart.click();
	    	 }
	    	 
	  /* public void scrolldown() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("dialog-notifications-success")));
	    ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 800);");
	
	    */
	    	 }


	    
    /*
    JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
	jsExecutor.executeScript("window.scroll(0,500);");
	WebElement ele = driver.findElement(By.id("hide-textbox"));
	//driver.findElement(By.id("hide-text")).click();
	jsExecutor.executeScript("arguments[0].click();", ele);
	jsExecutor.executeScript("document.getElementById('displayed-text').value = 'demo@123Gmail.com';");
	driver.findElement(By.id("show-textbox")).click();
	*/
