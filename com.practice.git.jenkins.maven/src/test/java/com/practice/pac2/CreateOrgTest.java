package com.practice.pac2;

import org.testng.annotations.Test;

import com.base_class.BaseClass;

public class CreateOrgTest extends BaseClass {
	@Test(groups="RT")
	public void createOrg() {
		System.out.println("Organization created");
	}
	
	@Test(groups = "ST")
	public void createOrgWthDate() {
		System.out.println("Organization created with date");
	}

}
