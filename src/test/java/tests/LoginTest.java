package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import utilities.ExcelUtil;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test(dataProvider = "loginData", dataProviderClass = ExcelUtil.class)
    public void loginTest(String username, String password) {
        log.info("Commencing login testing");
        LoginPage login = new LoginPage(getDriver());
        DashboardPage dashboard = login.login(username, password);

        if ("Admin".equals(username) && "admin123".equals(password)) {
            softAssert.assertTrue(dashboard.isDashboardDisplayed(),
                    "Dashboard should be displayed");
        } else {
            softAssert.assertTrue(login.isInvalidCredentialsMessageDisplayed(),
                    "Invalid credentials message should be displayed");
        }
        softAssert.assertAll();
    }
}