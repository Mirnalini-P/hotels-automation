package com.example.hotel.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Hotel input
    private By hotelInput =
            By.xpath("//input[contains(@placeholder,'Hotel name')]");
    private By autosuggestList =
            By.xpath("//ul[contains(@class,'suggestions')]//li");

    // Date boxes
    private By checkInBox =
            By.xpath("//label[text()='Check - In']/..//following-sibling::div");

    // Nationality
    private By nationalityDropdown =
            By.xpath("//div[contains(@class,'nationality_dropdown')]//input");

    private By nationalityOption(String nation) {
        return By.xpath(
                "//div[contains(@class,'nationality_dropdown')]//li[contains(text(),'" + nation + "')]"
        );
    }

    // Search
    private By searchHotelButton =
            By.xpath("//button[text()='Search Hotel']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // ---------------- HOTEL ----------------

    public void enterHotelName(String hotel) {
        WebElement field =
                wait.until(ExpectedConditions.visibilityOfElementLocated(hotelInput));
        field.clear();
        field.sendKeys(hotel);

        wait.until(ExpectedConditions.visibilityOfElementLocated(autosuggestList));
        List<WebElement> suggestions = driver.findElements(autosuggestList);

        for (WebElement option : suggestions) {
            if (option.getText().trim().equalsIgnoreCase(hotel.trim())) {
                option.click();
                return;
            }
        }

        if (!suggestions.isEmpty()) {
            suggestions.get(0).click();
        }
    }

    // ---------------- DATE RANGE ----------------

    public void selectCheckInAndCheckOut(String checkInExcel, String checkOutExcel) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate checkIn = LocalDate.parse(checkInExcel, formatter);
        LocalDate checkOut = LocalDate.parse(checkOutExcel, formatter);

        if (!checkOut.isAfter(checkIn)) {
            throw new RuntimeException("Check-out must be after check-in");
        }

        // Open calendar ONCE
        wait.until(ExpectedConditions.elementToBeClickable(checkInBox)).click();

        // Select range
        clickDate(checkIn);
        clickDate(checkOut);
    }

    private void clickDate(LocalDate date) {

        int day = date.getDayOfMonth();
        String suffix;

        if (day >= 11 && day <= 13) suffix = "th";
        else if (day % 10 == 1) suffix = "st";
        else if (day % 10 == 2) suffix = "nd";
        else if (day % 10 == 3) suffix = "rd";
        else suffix = "th";

        String ariaLabel =
                "Choose " +
                        date.format(DateTimeFormatter.ofPattern("EEEE, MMMM ")) +
                        day + suffix + ", " +
                        date.getYear();

        By dateLocator = By.xpath(
                "//div[contains(@class,'react-datepicker__day')" +
                        " and @aria-label=\"" + ariaLabel + "\"" +
                        " and @aria-disabled='false']"
        );

        WebElement dayElement =
                wait.until(ExpectedConditions.presenceOfElementLocated(dateLocator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});" +
                        "arguments[0].click();",
                dayElement
        );
    }

    // ---------------- NATIONALITY ----------------

    public void selectNationality(String nationality) {
        wait.until(ExpectedConditions.elementToBeClickable(nationalityDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(
                nationalityOption(nationality))).click();
    }

    // ---------------- SEARCH ----------------

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchHotelButton)).click();

    }
}
