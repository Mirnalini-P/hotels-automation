package com.example.hotel.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By switchToOtpLink = By.xpath("//p[text()='Login with OTP']");
    private By mobileInput = By.id("mobile");
    private By getOtpBtn = By.xpath("//div[@class='otp-login-text' and text()='Get OTP']");

    // Page Identifier after login
    private By searchPageIdentifier = By.xpath("//input[contains(@placeholder,'Hotel')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    public void openWebsite() {
        driver.get("https://www.codemagen.net/hotels");
    }

    public void switchToOtpLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(switchToOtpLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput));
    }

    public void enterMobileNumber(String mobile) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput));
        field.clear();
        field.sendKeys(mobile);
    }

    public void clickGetOtp() {
        wait.until(ExpectedConditions.elementToBeClickable(getOtpBtn)).click();
    }

    // Wait for hotels search screen
    public void waitForHotelsPage() {
        driver.get("https://www.codemagen.net/hotels");
    }
}
