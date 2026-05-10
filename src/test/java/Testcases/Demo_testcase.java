package Testcases;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Page_Object.Home_Page;

public class Demo_testcase {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
driver.manage().window().maximize();
Home_Page hP = new Home_Page(driver);
driver.navigate().refresh();
//hP.click_on_reg_link();
//hP.Validate_with_title("Register");

//hP.click_on_login_link();
//hP.Validate_with_title("Log in");

//hP.click_on_submit();
//hP.Validate_with_title("Search");
//driver.close();
}
}
/*
 *  org.openqa.selenium.UnhandledAlertException:
 * 
 * public void Validate_with_title(String match) {
    try {
        String title = driver.getTitle();
        if (title.contains(match)) {
            System.out.println("Test Pass");
        } else {
            System.out.println("Test Fail");
            System.out.println(title);
        }
    } catch (UnhandledAlertException e) {
        driver.switchTo().alert().accept();
        System.out.println("Unexpected alert handled!");
    }
}
*/
