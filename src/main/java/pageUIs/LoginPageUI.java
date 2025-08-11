package pageUIs;

public class LoginPageUI {
    public static final String USERNAME_TEXTBOX="Xpath=//input[@name='username']";
    public static final String PASSWORD_TEXTBOX="Xpath=//input[@placeholder='Password']";
    public static final String LOGIN_BUTTON="Xpath=//button[normalize-space()='Log In']";

    public static final String MESSAGE_VALIDATION="Xpath=//div[contains(@class, 'notification-message-default') and not(contains(@style, 'display: none'))]";
    public static final String FORGOT_PASSWORD_LINK="Xpath=//a[contains(@class, 'forgot-password')]";
    public static final String EMAIL_FORGOT_PASSWORD_TEXTBOX="Xpath=//input[@name='email']";
}
