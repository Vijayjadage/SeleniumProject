package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtil;

public class DashboardPage {
    WebDriver driver;
    private static final Logger log = LogManager.getLogger(DashboardPage.class);

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        try {
            return WaitUtil.waitForVisibility(driver, dashboardHeader).isDisplayed();
        } catch (Exception e) {
            log.warn("Dashboard is missing", e);
            return false;
        }
    }

    public AdminPage goToAdmin() {
        WaitUtil.waitForClickable(driver, adminMenu).click();
        log.info("Navigated to Admin module");
        return new AdminPage(driver);
    }

    public PIMPage goToPIM() {
        WaitUtil.waitForClickable(driver, pimMenu).click();
        log.info("Navigated to PIM module");
        return new PIMPage(driver);
    }

    public LeavePage goToLeave() {
        WaitUtil.waitForClickable(driver, leaveMenu).click();
        return new LeavePage(driver);
    }
}