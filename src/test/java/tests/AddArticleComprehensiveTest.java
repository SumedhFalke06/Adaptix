package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddArticlePageAdvanced;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

import com.aventstack.extentreports.Status;
import pages.LoginPage;
import tests.listeners.ExtentTestNGListener;

public class AddArticleComprehensiveTest extends BaseTest{

    private AddArticlePageAdvanced addArticlePage;

    private static final String TEST_USERNAME = "neeraj.choudhary";
    private static final String TEST_PASSWORD = "neeraj@2711";

    @BeforeClass
    public void setupTest() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get("https://testing.adaptix.in/");
        logger.info("Navigated to testing.adaptix.in");
        loginPage.enterUsername(TEST_USERNAME);
        loginPage.enterPassword(TEST_PASSWORD);
        loginPage.clickLogin(); logger.info("Clicked login button");
        try { Thread.sleep(3000); }
        catch (InterruptedException e)
        { Thread.currentThread().interrupt(); }
        String title = driver.getTitle(); Assert.assertEquals(title, "STB FIBC", "Login failed: Title is " + title);
        logger.info("Login successful - Page title: " + title);
         //Navigate to the specific form page
        driver.get("https://testing.adaptix.in/test/form/68d1115e717f7b696f70502a");
        logger.info("Navigated to the form page");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(), 'Submit')]")));
        addArticlePage = new AddArticlePageAdvanced(driver);
        System.out.println("Setup complete: Logged in and navigated to form page");
    }

    @BeforeMethod
    public void refreshPage() {

        driver.navigate().refresh();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Submit')]")));

        addArticlePage = new AddArticlePageAdvanced(driver);
    }

    @Test(description = "Create article with mandatory fields and file upload")
    public void testCreateArticleWithMandatoryFieldsAndFileUpload() throws IOException {

        try {

            ExtentTestNGListener.getTest().log(
                    Status.INFO,
                    "Creating article with mandatory fields"
            );

            addArticlePage.fillArticleName("P-A-01");

            addArticlePage.fillCustomerName("ABC");

            addArticlePage.fillArticleType("New Article");

            addArticlePage.fillProductType("FIBC");

            addArticlePage.fillPanelType("Circular");

            addArticlePage.fillFibcType("Type A");

            addArticlePage.fillFibcGrade("Standard");

            addArticlePage.fillSafetyFactor("5:1");

            addArticlePage.fillSwl("1000");

            addArticlePage.fillBagDimensions("100");

            addArticlePage.fillBagWeight("5");

           // addArticlePage.fillCreateDate("2023-01-01");

            String filePath = System.getProperty("java.io.tmpdir")
                    + "test_file.txt";

            File file = new File(filePath);

            if (!file.exists()) {

                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("Sample file upload content");
                }
            }

            addArticlePage.uploadFile(filePath);

            addArticlePage.clickSave();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            wait.until(ExpectedConditions.or(

                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[contains(text(),'Success')]")),

                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[contains(text(),'successfully')]"))
            ));

            Assert.assertTrue(
                    addArticlePage.isSuccessMessageDisplayed(),
                    "Success message not displayed"
            );

            ExtentTestNGListener.getTest().log(
                    Status.PASS,
                    "Article created successfully"
            );

        } catch (Exception e) {

            ExtentTestNGListener.getTest().log(
                    Status.FAIL,
                    e.getMessage()
            );

            throw e;
        }
    }
}