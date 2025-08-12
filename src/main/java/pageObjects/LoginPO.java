package pageObjects;

import common.BasePage;
import org.openqa.selenium.WebDriver;
import pageUIs.LoginPageUI;

public class LoginPO extends BasePage {
    private WebDriver driver;


    public LoginPO(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserName(String username){
        waitForElementVisible(driver, LoginPageUI.USERNAME_TEXTBOX);
        clickToElement(driver, LoginPageUI.USERNAME_TEXTBOX);
        sendKeyToElement(driver, LoginPageUI.USERNAME_TEXTBOX, username);
    }

    public void enterPassword(String password){
        waitForElementVisible(driver, LoginPageUI.PASSWORD_TEXTBOX);
        clickToElement(driver, LoginPageUI.PASSWORD_TEXTBOX);
        sendKeyToElement(driver, LoginPageUI.PASSWORD_TEXTBOX, password);
    }

    public DashboardPO clickLogin(){
        waitForElementClickable(driver, LoginPageUI.LOGIN_BUTTON);
        clickToElement(driver, LoginPageUI.LOGIN_BUTTON);
        return PageGenerator.getPageGenerator().getDashboardPO(driver);
    }

    public String getMessageValidation(){
        waitForElementVisible(driver, LoginPageUI.MESSAGE_VALIDATION);
        return getTextElement(driver, LoginPageUI.MESSAGE_VALIDATION);
    }

    public void clickForgot(){
        waitForElementClickable(driver, LoginPageUI.FORGOT_PASSWORD_LINK);
        clickToElement(driver, LoginPageUI.FORGOT_PASSWORD_LINK);
    }

    public boolean isLoginButtonEnabled(){
        waitForElementVisible(driver, LoginPageUI.LOGIN_BUTTON);
        return isElementEnabled(driver, LoginPageUI.LOGIN_BUTTON);
    }

    public boolean isForgotPasswordLinkDisplayed(){
        waitForElementVisible(driver, LoginPageUI.FORGOT_PASSWORD_LINK);
        return isElementDisplayed(driver, LoginPageUI.FORGOT_PASSWORD_LINK);
    }

    public boolean isEmailForgotTextboxDisplayed(){
        waitForElementVisible(driver, LoginPageUI.EMAIL_FORGOT_PASSWORD_TEXTBOX);
        return isElementDisplayed(driver, LoginPageUI.EMAIL_FORGOT_PASSWORD_TEXTBOX);
    }

    public boolean isPasswordMasked() {
        waitForElementVisible(driver, LoginPageUI.PASSWORD_TEXTBOX);
        return getElementAttribute(driver, LoginPageUI.PASSWORD_TEXTBOX, "type").equals("password");
    }

    public boolean isEmailAcceptOnly(){
        waitForElementVisible(driver, LoginPageUI.EMAIL_FORGOT_PASSWORD_TEXTBOX);
        return getElementAttribute(driver, LoginPageUI.EMAIL_FORGOT_PASSWORD_TEXTBOX, "type").equals("email");
    }
}
