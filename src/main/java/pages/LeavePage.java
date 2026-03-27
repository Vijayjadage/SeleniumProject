package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtil;

public class LeavePage {

    WebDriver driver;

    @FindBy(xpath = "//h6[text()='Leave']")
    private WebElement leaveHeader;

    @FindBy(xpath = "//button[normalize-space()='Apply'] | //a[contains(text(), 'Apply')]")
    private WebElement applyLeaveButton;

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isLeavePageDisplayed() {
        return WaitUtil.waitForVisibility(driver, leaveHeader).isDisplayed();
    }

    public void clickApplyLeave() {
        WaitUtil.waitForClickable(driver, applyLeaveButton).click();
    }
}