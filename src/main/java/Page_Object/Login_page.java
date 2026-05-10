package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
	WebDriver driver;
	 public Login_page(WebDriver driver) {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);

	 }
	 @FindBy(id = "Email")
		private WebElement email_tbelement;
	 
	 @FindBy(id = "Password")
		private WebElement pwd_tbelement;
	 
	 @FindBy(id = "RememberMe")
	     private WebElement rmbrme_tbelement;
	 
	@FindBy(xpath = "(//input[@type='submit'])[2]")
	 private WebElement loginbutton;
	 
	
	public void entertheemail(String email) {
		email_tbelement.clear();
		email_tbelement.sendKeys(email);
	}

	public void enterthepwd(String pwd) {
		pwd_tbelement.clear();
		pwd_tbelement.sendKeys(pwd);

}
	
	public void click_on_checkbox() {
		rmbrme_tbelement.click();
	 }


	public void click_on_login() {
		loginbutton.click();
	 }
	public void Validate_with_title(String match) {
		
		String title = driver.getTitle();
		if(title.contains(match)) {
			System.out.println("Test Pass");
		}
		else {
			System.out.println("Test Fail");
			System.out.println(title);
		}
	}
}