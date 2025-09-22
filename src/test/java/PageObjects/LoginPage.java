package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasicTests {

    @FindBy(xpath = "//input[@name='username']")
    WebElement UserNameInput;

    @FindBy(xpath = "//input[@type='password']")
    WebElement PasswordInput;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement LoginButton;

    @FindBy(xpath = "//div/p[contains(.,'Forgot your password? ')]")
    WebElement ForgotPasswordDiv;

    @FindBy(xpath = "//div/img[@alt='company-branding']")
    WebElement LogoImg;

    public LoginPage() {
        PageFactory.initElements(driver,this);
    }

    public void setPasswordInput(String Password) {
        PasswordInput.sendKeys(Password);
        System.out.println("Setting Password :"+Password);
    }

    public void setUserNameInput(String UserName) {

        if (UserNameInput.isDisplayed()){
            UserNameInput.sendKeys(UserName);
            System.out.println("Setting UserName :"+UserName);
        }
    }

    public DashBoardpage logIn(String username,String password) throws Exception{
        Thread.sleep(8*1000);
        setUserNameInput(username);
        setPasswordInput(password);
        ClickOnLogin();
        Thread.sleep(5*1000);
        return new DashBoardpage();
    }

    public DashBoardpage loginUsingAdmin() throws Exception{
        setUserNameInput(imputils.getUsername());
        setPasswordInput(imputils.getpassword());
        ClickOnLogin();
        return new DashBoardpage();
    }

    public DashBoardpage ClickOnLogin(){
        LoginButton.click();
        System.out.println("Clicked on Log in Button");
        return new DashBoardpage();
    }

    public ForgotPasswordPage ClickOnforgotPassword(){
        ForgotPasswordDiv.click();
        System.out.println("Clicked on Forgot Password Button");
        return new ForgotPasswordPage();
    }

    public void LogoExist(){
        if (LogoImg.isDisplayed()){
            System.out.println("LOGO is present");
        }else {
            System.out.println("Logo is not present");
        }

    }


}
