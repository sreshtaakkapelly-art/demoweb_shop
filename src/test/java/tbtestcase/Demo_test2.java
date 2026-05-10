package tbtestcase;

import org.testng.annotations.Test;

public class Demo_test2 {
	@Test(groups = "sanity")
	void demo1() {
	System.out.println("Test1");
	}
	@Test(groups = "smoke")
	void demo2() {
		System.out.println("Test2");	
	}
	@Test(groups = "reg")
	void demo3() {
		System.out.println("Test3");	
	}
	@Test(groups = "sanity")
	void demo4() {
		System.out.println("Test4");	
		
	}
}
