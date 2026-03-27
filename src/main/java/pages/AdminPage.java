package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtil;

public class AdminPage {

    WebDriver driver;
    private static final Logger log = LogManager.getLogger(AdminPage.class);

    @FindBy(xpath = "//h6[text()='Admin']")
    private WebElement adminHeader;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(xpath = "//label[contains(text(), 'Username')]/parent::div/following-sibling::div//input | //input[contains(@class,'oxd-input')]")
    private WebElement searchBox;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isAdminPageDisplayed() {
        return WaitUtil.waitForVisibility(driver, adminHeader).isDisplayed();
    }

    public void clickAddUser() {
        WaitUtil.waitForClickable(driver, addButton).click();
    }

    public void searchUser(String username) {
        WebElement box = WaitUtil.waitForVisibility(driver, searchBox);
        box.clear();
        box.sendKeys(username);
        WaitUtil.waitForClickable(driver, searchButton).click();
        log.info("Searched for user: " + username);
    }
}