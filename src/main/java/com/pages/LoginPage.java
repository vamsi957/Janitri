

package com.pages;
import org.openqa.selenium.By;

import com.base.BasePage;

public class LoginPage extends BasePage {

  private By usernameField = By.id("formEmail");
  private By passwordField = By.id("formPassword");
  private By loginButton = By.tagName("button");
  private By errorMessage = By.cssSelector(".invalid-credential-div .password-visible");
  private By maskButton = By.cssSelector(".passowrd-visible");


  public void setUsername(String username) {
    set(usernameField, username);
  }

  public void setPassword(String password) {
    set(passwordField, password);
  }

  public void clickLoginButton() {
    click(loginButton);
  }
  public void clickPasswordMaskIcon() {
	    click(maskButton);
	  }

  public void logIntoApplication(String username, String password) {
    setUsername(username);
    setPassword(password);
    clickLoginButton();
  }

  public String getErrorMessage() {
    return find(errorMessage).getText();
  }
  public boolean isPasswordMasked() {
	  clickPasswordMaskIcon();
	    return find(passwordField).getAttribute("type").equals("password");
	}
  public boolean isLoginButtonDisabled() {
	    return !find(loginButton).isEnabled();
	}
  public String getPasswordFieldType() {
	    return find(passwordField).getAttribute("type");
	  }


}