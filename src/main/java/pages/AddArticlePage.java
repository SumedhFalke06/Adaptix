package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddArticlePage extends BasePage {

    public AddArticlePage(WebDriver driver) {
        super(driver);
    }


    @FindBy(name = "articleName")
    WebElement articleNameField;

    @FindBy(name = "articleCode")
    WebElement articleCodeField;

    @FindBy(name = "description")
    WebElement descriptionField;

    @FindBy(name = "quantity")
    WebElement quantityField;

    @FindBy(name = "price")
    WebElement priceField;

    @FindBy(xpath = "//input[@type='file']")
    WebElement fileUploadField;

    @FindBy(xpath = "//button[contains(text(), 'Save')]")
    WebElement saveButton;

    @FindBy(xpath = "//div[contains(@class, 'success')] | //*[contains(text(), 'successfully')] | //*[contains(text(), 'Success')]")
    WebElement successMessage;


    public void fillArticleName(String articleName) {
        sendKeys(articleNameField, articleName);
        logger.info("Filled article name: " + articleName);
    }


    public void fillArticleCode(String articleCode) {
        sendKeys(articleCodeField, articleCode);
        logger.info("Filled article code: " + articleCode);
    }


    public void fillDescription(String description) {
        sendKeys(descriptionField, description);
        logger.info("Filled description: " + description);
    }


    public void fillQuantity(String quantity) {
        sendKeys(quantityField, quantity);
        logger.info("Filled quantity: " + quantity);
    }


    public void fillPrice(String price) {
        sendKeys(priceField, price);
        logger.info("Filled price: " + price);
    }


    public void uploadFile(String filePath) {
        fileUploadField.sendKeys(filePath);
        logger.info("Uploaded file: " + filePath);
    }


    public void clickSave() {
        click(saveButton);
        logger.info("Clicked Save button");
    }


    public boolean isSuccessMessageDisplayed() {
        try {
            boolean isDisplayed = isDisplayed(successMessage);
            if (isDisplayed) {
                logger.info("Success message is displayed: " + getText(successMessage));
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.warn("Success message not found: " + e.getMessage());
            return false;
        }
    }


    public String getSuccessMessage() {
        return getText(successMessage);
    }


    public void fillAllMandatoryFields(String articleName, String articleCode, String description, String quantity, String price) {
        fillArticleName(articleName);
        fillArticleCode(articleCode);
        fillDescription(description);
        fillQuantity(quantity);
        fillPrice(price);
    }
}
