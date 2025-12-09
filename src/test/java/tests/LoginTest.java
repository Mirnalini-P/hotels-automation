package tests;

import base.BaseTest;
import com.example.hotel.pages.LoginPage;
import org.testng.annotations.Test;
import utils.ExcelUtils;

import java.io.IOException;
import java.util.List;

public class LoginTest extends BaseTest {

    @Test
    public void loginViaOtpManualEntry() throws IOException {
        LoginPage login = new LoginPage(driver);
        ExcelUtils excel = new ExcelUtils("C:\\Users\\ADMIN\\Downloads\\login_test_data.xlsx");

        List<String> mobiles = excel.getMobileNumbers("LoginData");

        login.openWebsite();

        for (String mobile : mobiles) {
            System.out.println("Processing mobile: " + mobile);

            // Switch to OTP login and enter mobile
            login.switchToOtpLogin();
            login.enterMobileNumber(mobile);
            login.clickGetOtp();

            // Wait for user to manually type OTP in browser
            System.out.println("Enter OTP manually in the browser for mobile: " + mobile + " and press ENTER in console to continue...");
            try {
                System.in.read();  // Pause until user presses Enter
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Continue automated steps
            login.toggleKeepMeLoggedIn();
            login.clickLogin();

            System.out.println("Login attempted for: " + mobile);
            driver.navigate().refresh();
        }
    }
}
