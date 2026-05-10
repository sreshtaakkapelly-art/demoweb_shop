package Testcases;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Page_Object.Home_Page;
import Page_Object.Login_page;
import Page_Object.Reg_page;

public class login_testcase {
	@Test
	static void login1() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		
		Home_Page hPage = new Home_Page(driver);
		hPage.clickOnLogin();
		
		Login_page lg_page = new Login_page(driver);
		
		lg_page.entertheemail("sreshta.sadvija");
		lg_page.enterthepwd("Junnu");
		lg_page.click_on_checkbox();
		lg_page.click_on_login();
		lg_page.Validate_with_title("Demo Web Shop");
		Thread.sleep(2000);
		//driver.quit();
		
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		login1();
	}

}
