package tests;

import base.BaseTest;
import com.example.hotel.pages.LoginPage;
import com.example.hotel.pages.SearchPage;
import utils.ExcelUtils;

import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class LoginTest extends BaseTest {

    @Test
    public void loginAndSearch() throws IOException {

        LoginPage login = new LoginPage(driver);
        SearchPage search = new SearchPage(driver);

        ExcelUtils excel =
                new ExcelUtils("C:\\Users\\ADMIN\\Downloads\\login_test_data.xlsx");

        List<Object[]> dataList = excel.getSearchData("LoginData");

        login.openWebsite();

        for (Object[] row : dataList) {

            String mobile      = (String) row[0];
            String hotel       = (String) row[1];
            String checkIn     = (String) row[2];
            String checkOut    = (String) row[3];
            String nationality = (String) row[4];

            if (checkIn == null || checkIn.isEmpty()
                    || checkOut == null || checkOut.isEmpty()) {
                System.out.println("Skipping row for mobile: " + mobile);
                continue;
            }

            System.out.println("Processing mobile: " + mobile);

            try {
                // Login
                login.switchToOtpLogin();
                login.enterMobileNumber(mobile);
                login.clickGetOtp();

                System.out.println("Enter OTP manually and press ENTER...");
                System.in.read();

                login.waitForHotelsPage();

                // Search flow
                search.enterHotelName(hotel);
                search.selectCheckInAndCheckOut(checkIn, checkOut);
                search.selectNationality(nationality);
                search.clickSearch();

                System.out.println("Search completed for: " + hotel);

            } catch (Exception e) {
                System.out.println(
                        "Failed for mobile: " + mobile + " - " + e.getMessage()
                );
            }
        }
    }
}
