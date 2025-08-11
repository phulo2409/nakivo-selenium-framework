package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageGenerator {
    public static PageGenerator getPageGenerator(){
        return new PageGenerator();
    }

    public LoginPO getLoginPage(WebDriver driver){
        return new LoginPO(driver);
    }

    public DashboardPO getDashboardPO(WebDriver driver){
        return new DashboardPO(driver);
    }



}
