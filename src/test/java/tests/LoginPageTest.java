package tests;

import base.BaseTest;
import pages.LoginPage;

public class LoginPageTest extends BaseTest{
	
	LoginPage lp = new LoginPage(driver);
	public void login(String email_address , String password) {
		try {
		lp.loginWithData(email_address, password);
		}
		catch(Exception e) {
			throw new AssertionError();
		}
	}
	
	
	public void clickSignOut() {
		
	}
}
