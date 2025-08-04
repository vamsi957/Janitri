package com.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.HasDevTools;

public class BasePage {

  public static WebDriver driver;

  public void setDriver(WebDriver driver) {
    BasePage.driver = driver;
  }

  protected WebElement find(By locator) {
    return driver.findElement(locator);
  }

  protected void set(By locator, String text) {
    find(locator).clear();
    find(locator).sendKeys(text);
  }

  protected void click(By locator) {
    find(locator).click();
  }

  public static void delay(int milliseconds) {
    try {
      Thread.sleep(milliseconds);
    } catch(InterruptedException exc) {
      exc.printStackTrace();
    }
  }
  public static WebDriver createChromeDriverWithNotificationsAllowed() {
	    ChromeOptions options = new ChromeOptions();

	    WebDriver driver = new ChromeDriver(options);

	    DevTools devTools = ((HasDevTools) driver).getDevTools();
	    devTools.createSession();

	    Map<String, Object> permissions = new HashMap<>();
	    permissions.put("origin", "https://dev-dash.janitri.in");
	    permissions.put("permissions", Arrays.asList("notifications"));

	    ((ChromeDriver) driver).executeCdpCommand("Browser.grantPermissions", permissions);

	    return driver;
	}

}