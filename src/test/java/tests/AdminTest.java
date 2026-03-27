package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import utilities.ExcelUtil;
import pages.AdminPage;
import pages.DashboardPage;

public class AdminTest extends BaseClass {

    @Test(dataProvider = "adminData", dataProviderClass = ExcelUtil.class)
    public void searchUserTest(String user) {
        login();
        DashboardPage dashboard = new DashboardPage(getDriver());
        softAssert.assertTrue(dashboard.isDashboardDisplayed(),
                "Dashboard should be displayed");

        AdminPage admin = dashboard.goToAdmin();
        softAssert.assertTrue(admin.isAdminPageDisplayed(),
                "Admin Page should be displayed");

        admin.searchUser(user);
        softAssert.assertAll();
    }
}