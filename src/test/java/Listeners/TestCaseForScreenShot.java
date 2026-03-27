package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import com.crm.Listeners.BaseClassDws;

public class TestCaseForScreenShot extends BaseClassDws{
@Test(priority = 0)
	public void main1() {
		System.out.println("im main1");
	}

@Test(priority = 1)
public void main2() {
	System.out.println("im main1");
	fail();
}

@Test(priority = 2, dependsOnMethods = "main2")
public void main3() {
	System.out.println("im main1");
}

}
