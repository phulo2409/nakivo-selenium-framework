package com.nakivo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.DashboardPO;
import pageObjects.LoginPO;
import utils.ReadDataTest;

public class LoginTest {
    WebDriver driver;
    LoginPO loginPage;
    DashboardPO dashboardPO;

    @BeforeMethod
    public void beforeClass(){
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);
        driver = new ChromeDriver(options);
        driver.get("https://localhost:4443/c/login");
        loginPage = new LoginPO(driver);
    }

    @Test
    public void Login_01() {
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("/login"));
    }

    @Test
    public void Login_02() {
        loginPage.enterUserName("phulo2409");
        loginPage.enterPassword("97408530");
        dashboardPO = loginPage.clickLogin();
        Assert.assertTrue(dashboardPO.isLogOutButtonDisplayed());
        dashboardPO.logOut();
    }

    @Test
    public void Login_03(){
        loginPage.enterUserName("phulo123");
        loginPage.enterPassword("123456789");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");

        loginPage.enterUserName("phulo2409");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");
    }

    @Test
    public void Login_04(){
        loginPage.enterUserName("testuser.com");
        loginPage.enterPassword("97408530");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");

        loginPage.enterUserName("user_test_automation_example_with_long_address_for_testing_purposes_only_please_ignore_this_generated_email_address_used_for_ui_and_api_testing_very_long_just_for_demo_qa_team_project2025_longname@exampleautomationtestingdomain.com9");
        loginPage.enterPassword("97408530");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");

        driver.navigate().refresh();
        loginPage.enterUserName("phulo2409");
        loginPage.enterPassword("P@ssw0rd_Automation_Testing_ThisIsJustADemoForGeneratingAVeryLongPassword_2025_With_SpecialChars_And1234567890!@#$%^&*()_+=-LongPasswordForQA");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");
    }

    @Test(dataProvider = "loginData", dataProviderClass = ReadDataTest.class, priority = 5)
    public void Dynamic_Testing(String username, String password) {
        loginPage.enterUserName(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if(username.equalsIgnoreCase("phulo2409") && password.equalsIgnoreCase("97408530")){
            dashboardPO = new DashboardPO(driver);
            Assert.assertTrue(dashboardPO.isLogOutButtonDisplayed());
        } else {
            Assert.assertEquals(loginPage.getMessageValidation(), "Incorrect credentials.");
        }
    }

    @Test
    public void UI_Validation(){
        loginPage.enterUserName("");
        loginPage.enterPassword("");
        Assert.assertFalse(loginPage.isLoginButtonEnabled());

        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed());
        loginPage.clickForgot();
        Assert.assertTrue(loginPage.isEmailForgotTextboxDisplayed());
    }

    @Test
    public void Security_Validation(){
        Assert.assertTrue(loginPage.isPasswordMasked());
        loginPage.clickForgot();
        Assert.assertTrue(loginPage.isEmailAcceptOnly());
    }



    @AfterMethod
    public void cleanBrowser() {
        driver.quit();
    }
}
