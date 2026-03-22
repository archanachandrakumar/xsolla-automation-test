package pages;

import com.qa.config.Base;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JoinXsollaCommunity extends Base {
    WebDriverWait wait;
    public JoinXsollaCommunity() {
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//input[contains(@placeholder,'First')]")
    WebElement firstName;

    @FindBy(xpath = "//input[contains(@placeholder,'Last')]")
    WebElement lastName;

    @FindBy(xpath = "//input[contains(@placeholder,'Email')]")
    WebElement email;

    @FindBy(xpath = "//button[contains(text(),'Sign')]")
    WebElement signUpBtn;

    @FindBy(xpath = "//*[contains(text(),'required') or contains(text(),'invalid')]")
    WebElement errorMessage;

    public void fillForm(String f, String l, String e) {
        firstName.sendKeys(f);
        lastName.sendKeys(l);
        email.sendKeys(e);
    }

    public void clickSignUp() {
        signUpBtn.click();
    }

    public boolean isErrorDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
