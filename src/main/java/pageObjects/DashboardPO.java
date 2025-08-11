package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.DashboardPageUI;

public class DashboardPO extends BasePage {
    private WebDriver driver;


    public DashboardPO(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLogOutButtonDisplayed(){
        waitForElementVisible(driver, DashboardPageUI.LOGOUT_BUTTON);
        return isElementDisplayed(driver, DashboardPageUI.LOGOUT_BUTTON);
    }

    public void logOut(){
        waitForElementClickable(driver, DashboardPageUI.LOGOUT_BUTTON);
        clickToElement(driver, DashboardPageUI.LOGOUT_BUTTON);
        waitForElementClickable(driver, DashboardPageUI.LOGOUT_ACCOUNT_BUTTON);
        clickToElement(driver, DashboardPageUI.LOGOUT_ACCOUNT_BUTTON);
    }
}
