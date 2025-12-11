package Adactin_TestCases;

import org.testng.annotations.Test;



import Adactin_pageObjects.Login;
import BaseClass.base_class;

public class loginFunction extends base_class{
	public Login lg;
	@Test
	public void loginTests() {
		lg = new Login(driver);
		lg.setuname(rb.getString("Uname"));
		lg.setpassword(rb.getString("password"));
		lg.clicklogin();
	}
}
