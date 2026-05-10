package tbtestcase;

import org.testng.annotations.Test;

public class DEMO_TEST {

	//Normal method 
	//testmethods
	@Test(groups = {"smoke"})
	void demo1() {
	System.out.println("Test1");
	}
	@Test(groups = {"reg"})
	void demo2() {
		System.out.println("Test2");	
	}
	@Test(groups = {"sanity"})
	void demo3() {
		System.out.println("Test3");	
	}
	@Test()
	void demo4() {
		System.out.println("Test4");	
		
	}
}
