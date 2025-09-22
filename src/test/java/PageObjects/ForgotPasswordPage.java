package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ForgotPasswordPage extends BasicTests {

    @FindBy(xpath = "//h6")
    WebElement Heading;

    @FindBy(xpath = "//input[@name=\"username\"]")
    WebElement UserNameInput;
    @FindBy(xpath = "//button[1]")
    WebElement CAncelButton;

    @FindBy(xpath = "//button[2]")
    WebElement ResetPasswordButton;

    @FindBy(xpath = "//label")
    WebElement UserNameLabel;

    public void setUserNameInput(String userName) {
        UserNameInput.sendKeys(userName);
        System.out.println("Setting UserName");
    }

    public void ValidateHeading(String heading) {
        System.out.println("Validating Heading");
        Assert.assertEquals(Heading.getText(),heading);
    }

    public void ValidateUsernamelabel(String Usernamelabel) {
        System.out.println("Validating Heading");
        Assert.assertEquals(UserNameLabel.getText(),Usernamelabel);
    }

    public LoginPage clickCancelButton() {
       CAncelButton.click();
        System.out.println("Clicked on cancel button");
        return new LoginPage();
    }

    public ResetPassword clickResetPasswordButtonButton() {
        ResetPasswordButton.click();
        System.out.println("Clicked on ResetPassword button");
        return new ResetPassword();
    }



    public  ForgotPasswordPage(){
        PageFactory.initElements(driver,this);
    }

}
