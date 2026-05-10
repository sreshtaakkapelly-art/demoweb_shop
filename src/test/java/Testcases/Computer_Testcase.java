package Testcases;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;

import Page_Object.Computer_page;
import Page_Object.Home_Page;
import Page_Object.Reg_page;

public class Computer_Testcase {
	static void Desktopcase1() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		
		Home_Page hPage = new Home_Page(driver);
        hPage.clickOnComputers();
		
		Computer_page  c_page = new Computer_page (driver);
	
	c_page.hovertheMouse(Staus+ Status);
	c_page.clickOnDesktops();
	c_page.selectsortby("Price: Low to High");
	c_page.selectdisplay("4");
	c_page.selectview("Grid");
	c_page.click_add_to_cart();
	c_page.select_processor_rdbtn();
	c_page.select_ram_rdbtn();
	c_page.select_hdd_rdbtn();
	c_page.select_image_checkbox();
	c_page.select_officesuite_checkbox();
	c_page.select_otherofficesuite_checkbox();
	c_page.enterthequantity("2");
	c_page.click_add_to_cart1();
//	page.scrolldown();
	Thread.sleep(5000);
   driver.quit();
}

	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		Desktopcase1();
		
		
	}

}
