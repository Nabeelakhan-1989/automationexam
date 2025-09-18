package testpackage;

import org.testng.annotations.Test;

import basepackage.baseclass;
import pagepackage.pageclass;

public class testclass extends baseclass{

	@Test
	public void start()
	{
		 pageclass obj = new pageclass(driver);
		 obj.closewindow();
		 obj.LogoPresent();
		 obj.BrokenLinks();
		 obj.clickfindcourse();
		 obj.verifytitle();
		 obj.closeandback();
		 obj.mouseaboutus();
		 obj.scroolandclickcareer();
		 
	}
	
	
}
