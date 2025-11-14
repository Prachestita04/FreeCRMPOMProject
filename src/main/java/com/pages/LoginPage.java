package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By emailId = By.name("email");
    private By password = By.name("password");
    private By forgotPasswordLink = By.xpath("//a[text()='Forgot your password?']");
    private By loginBtn = By.xpath("//div[text()='Login']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getLoginPageTitle() {
        return driver.getTitle();
    }

    public boolean isForgotPasswordLinkExists() {
        return driver.findElement(forgotPasswordLink).isDisplayed();
    }

    public void enterUsername(String uName) {
        driver.findElement(emailId).sendKeys(uName);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickOnLogin() {
        driver.findElement(loginBtn).click();
    }

    public LandingPage doLogin(String uName, String pass) {
        driver.findElement(emailId).sendKeys(uName);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
        System.out.println("Login button clicked successfully");
        return new LandingPage(driver);
    }
}
