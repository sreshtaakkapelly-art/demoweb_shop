package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Reg_page {
WebDriver driver;
 public Reg_page(WebDriver driver) {
	 this.driver = driver;
	 PageFactory.initElements(driver, this);
	 
 }
    @FindBy(id = "gender-male")
	private WebElement gender_male_Rdbtn;
    
    @FindBy(id = "gender-female")
	private WebElement gender_female_Rdbtn;

	@FindBy(name = "FirstName")
	private WebElement firstName_tbElement;
	
	@FindBy(name = "LastName")
	private WebElement lastName_tbElement;
	
	@FindBy(name = "Email")
	private WebElement email_tbElement;
	
	@FindBy(name = "Password")
	private WebElement password_tbElement;
	
	@FindBy(name = "ConfirmPassword")
	private WebElement confirmPassword_tbElement;
	
	@FindBy(name = "register-button")
	private WebElement registerbutton;
	
	
	
	//action methods
	public void selectgender(String gender) {
		if(gender.equalsIgnoreCase("Male")) {
			gender_male_Rdbtn.click();
		}
		else if (gender.equalsIgnoreCase("Female")) {
			gender_female_Rdbtn.click();
		}
		else {
			System.out.println("Invalid gender" + gender);
		}
	}

	public void enterthefn(String fn) {
		firstName_tbElement.clear();
		firstName_tbElement.sendKeys(fn);
		
	}
	
	public void entertheln(String ln) {
		lastName_tbElement.clear();
		lastName_tbElement.sendKeys(ln);
	}
	public void entertheemail(String email) {
		email_tbElement.clear();
		email_tbElement.sendKeys(email);
	}

	public void enterthepwd(String pwd) {
		password_tbElement.clear();
		password_tbElement.sendKeys(pwd);

}
	public void enterthecfpwd(String cfpwd) {
		confirmPassword_tbElement.clear();
		confirmPassword_tbElement.sendKeys(cfpwd);
	}
	
	public void click_on_reg_button() {
		registerbutton.click();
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
