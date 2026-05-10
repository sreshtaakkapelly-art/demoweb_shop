package Testcases;

import org.testng.annotations.Test;

public class Demo_testng extends TestBase{
    @Test
	void Test1() {System.out.println("Test1");}
    @Test
void Test2() {System.out.println("Test2");}
@Test	
void Test3() {System.out.println("Test3");}
@Test	(priority = -1)
void Test4() {System.out.println("Test4");}
}
