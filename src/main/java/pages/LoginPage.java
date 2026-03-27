package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtil;

public class LoginPage {
    WebDriver driver;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @FindBy(name = "username")
    private WebElement username;

    @FindBy(name = "password")
    private WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[text()='Invalid credentials'] | //p[contains(@class, 'oxd-text') and text()='Invalid credentials']")
    private WebElement invalidCredentialsMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String user) {
        try {
            WaitUtil.waitForVisibility(driver, username).clear();
            username.sendKeys(user);
            log.info("Entered username");
        } catch (Exception e) {
            log.error("Failed entering username", e);
        }
    }

    public void enterPassword(String pass) {
        WaitUtil.waitForVisibility(driver, password).clear();
        password.sendKeys(pass);
    }

    public void clickLogin() {
        WaitUtil.waitForClickable(driver, loginButton).click();
        log.info("Clicked login button");
    }

    public boolean isInvalidCredentialsMessageDisplayed() {
        try {
            return WaitUtil.waitForVisibility(driver, invalidCredentialsMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public DashboardPage login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
        return new DashboardPage(driver);
    }
}