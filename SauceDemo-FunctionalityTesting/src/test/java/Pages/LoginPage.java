package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    public WebElement usernameFiled;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "login-button")
    public WebElement loginButton;

    @FindBy(tagName = "h3")
    public WebElement errorMessage;

    //------------------------------

    public void inputValidUserName(String validUsername) {
        usernameFiled.clear();
        usernameFiled.sendKeys(validUsername);
    }
    public void inputValidPassword(String validPassword) {
        passwordField.clear();
        passwordField.sendKeys(validPassword);
    }
    public void clickLoginButton() {
        loginButton.click();
    }
    public String getErrorMessage() {
        return errorMessage.getText();
    }
    public void inputInvalidPassword(String invalidPassword) {
        passwordField.clear();
        passwordField.sendKeys(invalidPassword);
    }
    public void inputInvalidUsername(String invalidUsername) {
        usernameFiled.clear();
        usernameFiled.sendKeys(invalidUsername);
    }
    public void emptyUsernameField() {
        usernameFiled.clear();
    }
    public void emptyPasswordField() {
        passwordField.clear();
    }

}
