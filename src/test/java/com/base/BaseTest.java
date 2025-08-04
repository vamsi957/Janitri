package com.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.pages.LoginPage;

public class BaseTest {

  protected WebDriver driver;
  protected BasePage basePage;
  protected LoginPage loginPage;
  private String url = "https://dev-dash.janitri.in/";

  @BeforeClass
  public void setUp() {
      driver = BasePage.createChromeDriverWithNotificationsAllowed(); 
      driver.manage().window().maximize();
      driver.get(url); 

      basePage = new BasePage();
      basePage.setDriver(driver);
      loginPage = new LoginPage();
  }


  @AfterClass
  public void tearDown() {
    driver.quit();
  }
}
