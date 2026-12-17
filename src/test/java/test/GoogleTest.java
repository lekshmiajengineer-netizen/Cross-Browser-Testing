package test;

import org.testng.annotations.Test;

import base.BaseClass;
import page.GooglePage;

public class GoogleTest extends BaseClass{
	
	@Test
	
	 
	public void callGoogle()
	{
		GooglePage obj=new GooglePage(driver);
		obj.openGoogle();
		String title=obj.getPageTitle();
		System.out.println(title);
		
				
	}
	

}
