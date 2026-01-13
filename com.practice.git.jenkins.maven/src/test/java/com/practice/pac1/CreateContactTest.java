package com.practice.pac1;

//import org.testng.Assert;
import org.testng.annotations.Test;

import com.base_class.BaseClass;

public class CreateContactTest extends BaseClass {
	@Test(groups="RT")
	public void createContact(){
//		Assert.assertEquals(false, true);
		System.out.println("Contact created");
	}
	
	@Test(groups = "ST")
	public void createContactWthDate() {
		System.out.println("Contact created with date");
//		Assert.assertEquals(false, true);
	}
}
