package Testcases;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Page_Object.Home_Page;
import Page_Object.Reg_page;

public class testcase_register extends TestBase {
	@Test
	static void test1() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		
		Home_Page hPage = new Home_Page(driver);
		hPage.clickOnRegister();
		
		Reg_page reg_page = new Reg_page(driver);
		reg_page.selectgender("Male");
		reg_page.enterthefn("123");
		reg_page.entertheln("345");
		reg_page.entertheemail("abc@mail.com");
		reg_page.enterthepwd("abc@123");
		reg_page.enterthecfpwd("abc@123");
		reg_page.click_on_reg_button();
		Thread.sleep(2000);
		driver.close();
		
	}

	//public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
//test1();

	}


