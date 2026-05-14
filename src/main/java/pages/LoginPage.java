package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "username")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    @FindBy(xpath = "//*[contains(text(), 'FIBC T')]")
    WebElement fibctMenu;

    @FindBy(xpath = "//*[contains(text(), 'Master')]")
    WebElement master;

    @FindBy(xpath = "//*[contains(text(), 'Add Article')]")
    WebElement addarticle;

    @FindBy(xpath = "//*[contains(text(), 'Work Order')]")
    WebElement workorder;

    public void enterUsername(String user) {
        sendKeys(username, user);
    }

    public void enterPassword(String pass) {
        sendKeys(password, pass);
    }

    public void clickLogin() {
        click(loginBtn);
    }
    public void clickFIBCTMenu() {
        click(fibctMenu);
    }
    public void clickMaster() {
        click(master);
    }
    public void clickAddArticle() {
        click(addarticle);
    }
    public void clickWorkorder() {
        click(workorder);
    }
}
