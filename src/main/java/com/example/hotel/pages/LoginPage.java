package com.example.hotel.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By mobileInput = By.id("mobile");
    private By getOtpBtn = By.xpath("//div[@class='otp-login-text' and text()='Get OTP']");
    private By loginBtn = By.xpath("//div[@class='otp-login-text' and text()='Login']");
    private By switchToOtpLink = By.xpath("//p[text()='Login with OTP']");
    private By keepMeLoggedInCheckbox = By.cssSelector("div.checkbox_container input[type='checkbox']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openWebsite() {
        driver.get("https://www.codemagen.net/hotels");
    }

    public void switchToOtpLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(switchToOtpLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput));
    }

    public void enterMobileNumber(String mobile) {
        WebElement mobileField = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput));
        mobileField.clear();
        mobileField.sendKeys(mobile);
    }

    public void clickGetOtp() {
        wait.until(ExpectedConditions.elementToBeClickable(getOtpBtn)).click();
    }

    public void toggleKeepMeLoggedIn() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(keepMeLoggedInCheckbox));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }
}
