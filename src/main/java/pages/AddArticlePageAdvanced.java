package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddArticlePageAdvanced extends BasePage {

    public AddArticlePageAdvanced(WebDriver driver) {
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

    @FindBy(xpath = "//button[contains(text(), 'Cancel')] | //button[contains(text(), 'Reset')]")
    WebElement cancelButton;


    @FindBy(name = "category")
    WebElement categoryDropdown;

    @FindBy(name = "status")
    WebElement statusDropdown;

    @FindBy(xpath = "//div[contains(@class, 'success')] | //*[contains(text(), 'successfully')] | //*[contains(text(), 'Success')]")
    WebElement successMessage;

    @FindBy(xpath = "//div[contains(@class, 'error')] | //div[contains(@class, 'alert-danger')] | //*[contains(text(), 'Error')] | //*[contains(text(), 'error')]")
    WebElement errorMessage;

    @FindBy(xpath = "//span[contains(@class, 'error')] | //div[contains(@class, 'field-error')] | //*[contains(text(), 'required')] | //*[contains(text(), 'mandatory')]")
    WebElement validationMessage;


    @FindBy(xpath = "//div[contains(text(), 'file')] | //*[contains(text(), 'format')] | //*[contains(text(), 'File')]")
    WebElement fileErrorMessage;

    @FindBy(xpath = "//*[contains(text(), 'already exists')] | //*[contains(text(), 'duplicate')] | //*[contains(text(), 'Duplicate')]")
    WebElement duplicateMessage;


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


    public void selectCategory(String categoryValue) {
        click(categoryDropdown);
        WebElement option = driver.findElement(org.openqa.selenium.By.xpath("//option[text()='" + categoryValue + "']"));
        click(option);
        logger.info("Selected category: " + categoryValue);
    }

    public void selectStatus(String statusValue) {
        click(statusDropdown);
        WebElement option = driver.findElement(org.openqa.selenium.By.xpath("//option[text()='" + statusValue + "']"));
        click(option);
        logger.info("Selected status: " + statusValue);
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
        try {
            return getText(successMessage);
        } catch (Exception e) {
            logger.error("Could not retrieve success message: " + e.getMessage());
            return "";
        }
    }


    public boolean isValidationMessageDisplayed() {
        try {
            boolean isDisplayed = isDisplayed(validationMessage);
            if (isDisplayed) {
                logger.info("Validation message is displayed: " + getText(validationMessage));
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.warn("Validation message not found: " + e.getMessage());
            return false;
        }
    }

    public String getValidationMessage() {
        try {
            return getText(validationMessage);
        } catch (Exception e) {
            logger.error("Could not retrieve validation message: " + e.getMessage());
            return "";
        }
    }


    public void enterInvalidNumericData(String fieldName, String invalidData) {
        WebElement field = null;
        
        if (fieldName.equalsIgnoreCase("quantity")) {
            field = quantityField;
        } else if (fieldName.equalsIgnoreCase("price")) {
            field = priceField;
        }
        
        if (field != null) {
            field.clear();
            field.sendKeys(invalidData);
            logger.info("Entered invalid data in " + fieldName + ": " + invalidData);
        }
    }

    public String getFieldValue(String fieldName) {
        WebElement field = null;
        
        if (fieldName.equalsIgnoreCase("quantity")) {
            field = quantityField;
        } else if (fieldName.equalsIgnoreCase("price")) {
            field = priceField;
        } else if (fieldName.equalsIgnoreCase("articleCode")) {
            field = articleCodeField;
        }
        
        if (field != null) {
            return field.getAttribute("value");
        }
        return "";
    }


    public boolean isFileErrorMessageDisplayed() {
        try {
            boolean isDisplayed = isDisplayed(fileErrorMessage);
            if (isDisplayed) {
                logger.info("File error message is displayed: " + getText(fileErrorMessage));
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.warn("File error message not found: " + e.getMessage());
            return false;
        }
    }

    public String getFileErrorMessage() {
        try {
            return getText(fileErrorMessage);
        } catch (Exception e) {
            logger.error("Could not retrieve file error message: " + e.getMessage());
            return "";
        }
    }


    public boolean isDuplicateMessageDisplayed() {
        try {
            boolean isDisplayed = isDisplayed(duplicateMessage);
            if (isDisplayed) {
                logger.info("Duplicate validation message is displayed: " + getText(duplicateMessage));
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.warn("Duplicate message not found: " + e.getMessage());
            return false;
        }
    }

    public String getDuplicateMessage() {
        try {
            return getText(duplicateMessage);
        } catch (Exception e) {
            logger.error("Could not retrieve duplicate message: " + e.getMessage());
            return "";
        }
    }


    public void enterSpecialCharacters(String fieldName, String specialChars) {
        WebElement field = null;
        
        if (fieldName.equalsIgnoreCase("articleCode")) {
            field = articleCodeField;
        } else if (fieldName.equalsIgnoreCase("articleName")) {
            field = articleNameField;
        }
        
        if (field != null) {
            field.clear();
            field.sendKeys(specialChars);
            logger.info("Entered special characters in " + fieldName + ": " + specialChars);
        }
    }


    public boolean doesFieldAcceptInput(String fieldName) {
        String fieldValue = getFieldValue(fieldName);
        logger.info("Field " + fieldName + " current value: " + fieldValue);
        return !fieldValue.isEmpty();
    }


    public void fillAllMandatoryFields(String articleName, String articleCode, String description, String quantity, String price) {
        fillArticleName(articleName);
        fillArticleCode(articleCode);
        fillDescription(description);
        fillQuantity(quantity);
        fillPrice(price);
        logger.info("All mandatory fields filled successfully");
    }


    public void clearAllFields() {
        articleNameField.clear();
        articleCodeField.clear();
        descriptionField.clear();
        quantityField.clear();
        priceField.clear();
        logger.info("All fields cleared");
    }


    public void clickCancel() {
        click(cancelButton);
        logger.info("Clicked Cancel button");
    }


    public boolean isErrorMessageDisplayed() {
        try {
            boolean isDisplayed = isDisplayed(errorMessage);
            if (isDisplayed) {
                logger.info("Error message is displayed: " + getText(errorMessage));
            }
            return isDisplayed;
        } catch (Exception e) {
            logger.warn("Error message not found: " + e.getMessage());
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return getText(errorMessage);
        } catch (Exception e) {
            logger.error("Could not retrieve error message: " + e.getMessage());
            return "";
        }
    }
}
