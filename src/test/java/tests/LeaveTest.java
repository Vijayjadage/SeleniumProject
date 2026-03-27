package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import utilities.ExcelUtil;
import pages.DashboardPage;
import pages.LeavePage;

public class LeaveTest extends BaseClass {

    @Test(dataProvider = "leaveData", dataProviderClass = ExcelUtil.class)
    public void applyLeaveTest(String leaveType) {
        login();
        DashboardPage dashboard = new DashboardPage(getDriver());
        LeavePage leave = dashboard.goToLeave();
        softAssert.assertTrue(leave.isLeavePageDisplayed(),
                "Leave Page should be displayed");
        leave.clickApplyLeave();
        softAssert.assertAll();
    }
}
