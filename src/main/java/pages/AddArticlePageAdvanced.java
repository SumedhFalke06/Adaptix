package pages;

import base.BasePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class AddArticlePageAdvanced extends BasePage {

    public AddArticlePageAdvanced(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "(//input[@id='805beaec-0ed4-4a44-9376-b9646b95d1c5'])[1]")
    WebElement customerNameField;

    @FindBy(xpath = "(//input[@id='ff955001-9119-44da-9b4a-b6f406f28f2c'])[1]")
    WebElement articleNameField;

    @FindBy(xpath = "(//div[@class='css-dsgrqj'])[3]")
    WebElement articleTypeField;

    @FindBy(xpath = "(//div[@class='css-dsgrqj'])[4]")
    WebElement productTypeFiels;

    @FindBy(xpath = "(//input[@id='d707c99e-c1d7-447a-8235-c2f73d175241'])[1]")
    WebElement panelTypeField;

    @FindBy(xpath = "(//input[@id='a824936c-d926-4e80-8df9-b29a1a73e6da'])[1]")
    WebElement fibcTypeField;

    @FindBy(xpath = "(//input[@id='5f8cec66-3006-40c1-9ca3-2b960445f423'])[1]")
    WebElement fibcGradeField;

    @FindBy(xpath = "(//input[@id='0cbf5f51-4c4f-4a48-9446-4c854a99d396'])[1]")
    WebElement safetyFactorField;

    @FindBy(xpath = "(//input[@id='16cb0189-b386-4ffb-9c5c-92eea2825383'])[1]")
    WebElement swlField;

    @FindBy(xpath = "//*[@id=\"e2a74ab0-b9de-488a-a8ce-39f6a7677367\"]")
    WebElement bagDimensionsField;

    @FindBy(xpath = "(//input[@id='9f678c10-d780-4397-a789-c3dd0fe624e8'])[1]")
    WebElement bagWeightField;

    @FindBy(xpath = "(//input[@id='eb519dff-db9a-49b7-88ec-4eb30fba53e3'])[1]")
    WebElement createDateField;

    @FindBy(xpath = "(//input[@id='715187d9-a33e-4a1b-86d2-f7abde97ddd7'])[1]")
    WebElement fileUploadField;

    @FindBy(xpath = "//button[contains(text(),'Submit')]")
    WebElement saveButton;

    @FindBy(xpath =
            "//*[contains(text(),'Success')] | " +
                    "//*[contains(text(),'successfully')]")
    WebElement successMessage;

    public void selectDropdown(WebElement element, String value) {

        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();

        Actions actions = new Actions(driver);

        actions.pause(Duration.ofSeconds(1))
                .sendKeys(value)
                .pause(Duration.ofSeconds(2))
                .sendKeys(Keys.ARROW_DOWN)
                .pause(Duration.ofSeconds(1))
                .sendKeys(Keys.ENTER)
                .build()
                .perform();

        logger.info("Selected value: " + value);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void fillArticleName(String value) {
        selectDropdown(articleNameField, value);
    }

    public void fillCustomerName(String value) {
        selectDropdown(customerNameField, value);
    }

    public void fillArticleType(String value) {
        selectDropdown(articleTypeField, value);
    }

    public void fillProductType(String value) {
        selectDropdown(productTypeFiels, value);
    }

    public void fillPanelType(String value) {
        selectDropdown(panelTypeField, value);
    }

    public void fillFibcType(String value) {
        selectDropdown(fibcTypeField, value);
    }

    public void fillFibcGrade(String value) {
        selectDropdown(fibcGradeField, value);
    }

    public void fillSafetyFactor(String value) {
        selectDropdown(safetyFactorField, value);
    }

    public void fillSwl(String value) {
        selectDropdown(swlField, value);
    }

    public void fillBagDimensions(String value) {
        selectDropdown(bagDimensionsField, value);

        logger.info("Entered bag dimensions: " + value);
    }

    public void fillBagWeight(String value) {
        selectDropdown(bagWeightField, value);

        logger.info("Entered bag weight: " + value);
    }

//    public void fillCreateDate(String value) {
//
//
//        createDateField.clear();
//        createDateField.sendKeys(value);
//
//        logger.info("Entered create date: " + value);
//    }

    public void uploadFile(String filePath) {

        fileUploadField.sendKeys(filePath);

        logger.info("Uploaded file: " + filePath);
    }

    public void clickSave() {

        wait.until(ExpectedConditions.elementToBeClickable(saveButton));

        saveButton.click();

        logger.info("Clicked submit button");
    }

    public boolean isSuccessMessageDisplayed() {

        try {

            wait.until(ExpectedConditions.visibilityOf(successMessage));

            return successMessage.isDisplayed();

        } catch (Exception e) {

            logger.error("Success message not displayed");

            return false;
        }
    }
}