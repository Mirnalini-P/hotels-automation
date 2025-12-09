package tests;

import base.BaseTest;
import com.example.hotel.pages.LoginPage;
import utils.ExcelUtils;
import org.testng.annotations.Test;

import java.util.List;

public class LoginTest extends BaseTest {

    @Test
    public void loginViaOtpManualEntry() throws Exception {

        LoginPage login = new LoginPage(driver);
        ExcelUtils excel = new ExcelUtils("C:\\Users\\ADMIN\\Downloads\\login_test_data.xlsx");

        List<String> mobiles = excel.getMobileNumbers("LoginData");

        login.openWebsite();

        for (String mobile : mobiles) {

            System.out.println("Processing mobile: " + mobile);

            login.switchToOtpLogin();
            login.enterMobileNumber(mobile);
            login.clickGetOtp();

            System.out.println("Enter OTP manually in browser. Press ENTER in console to continue...");
            System.in.read();   // Wait for user

            // ⭐ Redirect to hotels page
            login.goToHotelsPage();

            System.out.println("Moved to hotels page successfully for: " + mobile);
        }
    }
}
