package com.Automation.BMS_Createorganization;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baseclass.BaseTest;
import pages.Organization_Page;

public class create_organization extends BaseTest {

	@Parameters({"user_name","password"})
	@Test
	public void TC002(String user_name,String password) {
		login_user(user_name, password);
		Organization_Page op = new Organization_Page(driver);
		op.click_create_bn();
		op.fill_Org_details("akalinit", "erdd@gmail.com", "0787010189");
		op.click_submit_bn();
		
	}

}
