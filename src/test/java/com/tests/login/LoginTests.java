
package com.tests.login;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;

public class LoginTests extends BaseTest {
	@Test
	public void testLoginButtonDisabledWhenFieldsAreEmpty() {

		loginPage.setUsername("");
		loginPage.setPassword("");

		Assert.assertTrue(loginPage.isLoginButtonDisabled());
	}

	@Test
	  public void testPasswordMaskedButton() {
	    loginPage.setPassword("dummyPassword");

	    Assert.assertEquals(loginPage.getPasswordFieldType(), "password", "Password should be masked initially.");

	    loginPage.clickPasswordMaskIcon();
	    Assert.assertEquals(loginPage.getPasswordFieldType(), "text", "Password should be visible after clicking mask icon.");

	    loginPage.clickPasswordMaskIcon();
	    Assert.assertEquals(loginPage.getPasswordFieldType(), "password", "Password should be masked again after second click.");
	  }

	@Test
	public void testLoginErrorMessage() {
		loginPage.setUsername("exuser");
		loginPage.setPassword("123456");
		loginPage.clickLoginButton();
		String actualMessage = loginPage.getErrorMessage();
		Assert.assertTrue(actualMessage.contains("Invalid Credentials"));
	}
  
  
}
