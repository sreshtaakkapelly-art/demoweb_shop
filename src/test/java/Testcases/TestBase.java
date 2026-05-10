package Testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
public class TestBase {
	@BeforeMethod
	void before_test_method() {
		System.out.println("test start");
	}
	@AfterMethod
	void after_test_method() {
		System.out.println("test end");
	}
}
