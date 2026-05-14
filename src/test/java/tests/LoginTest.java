package tests;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import tests.listeners.ExtentTestNGListener;

public class LoginTest extends BaseTest {
    LoginPage login;

    @Test
    public void login() {
        login = new LoginPage(driver);

        driver.get("https://testing.adaptix.in/");
        ExtentTestNGListener.getTest().log(Status.INFO, "Navigated to login page");

        login.enterUsername("neeraj.choudhary");
        ExtentTestNGListener.getTest().log(Status.INFO, "Entered username");

        login.enterPassword("neeraj@2711");
        ExtentTestNGListener.getTest().log(Status.INFO, "Entered password");

        login.clickLogin();
        ExtentTestNGListener.getTest().log(Status.INFO, "Clicked login button");

        String Title = driver.getTitle();
        Assert.assertEquals(Title, "STB FIBC");
        ExtentTestNGListener.getTest().log(Status.PASS, "Login successful, title verified");
    }

    @Test(dependsOnMethods = "login")
    public void FIBC_T() {
        login.clickFIBCTMenu();
        ExtentTestNGListener.getTest().log(Status.INFO, "Clicked FIBC T menu");

        Assert.assertTrue(driver.getTitle().contains("STB FIBC"));
        ExtentTestNGListener.getTest().log(Status.PASS, "FIBC T menu title verified");

        login.clickMaster();
        ExtentTestNGListener.getTest().log(Status.INFO, "Clicked Master");

        login.clickWorkorder();
        ExtentTestNGListener.getTest().log(Status.INFO, "Clicked Workorder");

        login.clickAddArticle();
        ExtentTestNGListener.getTest().log(Status.INFO, "Clicked Add Article");

        Assert.assertTrue(driver.getTitle().contains("STB FIBC"));
        ExtentTestNGListener.getTest().log(Status.PASS, "Add Article page title verified");
    }
}
