package testCases;

import PageObjects.ForgotPasswordPage;
import PageObjects.LoginPage;
import PageObjects.ResetPassword;
import base.BasicTests;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ForgotPassword extends BasicTests {

    LoginPage loginPage;

    @BeforeMethod
    public void Setup() throws Exception {
        LaunchBrowser();
    }

    @AfterMethod
    public void TearDown(){
        CloseBrowser();
    }


    @Test
    public void ValidateForgotPassword() throws Exception{

        Thread.sleep(8*1000);
        loginPage = new LoginPage();
        ForgotPasswordPage forgotPasswordPage = loginPage.ClickOnforgotPassword();

        Thread.sleep(8*1000);

        forgotPasswordPage.ValidateHeading("Reset Password");
        forgotPasswordPage.ValidateUsernamelabel("Username");

        forgotPasswordPage.setUserNameInput("admin");

        ResetPassword resetPassword =forgotPasswordPage.clickResetPasswordButtonButton();

        Thread.sleep(8*1000);

        resetPassword.ValidateHeadline("Reset Password link sent successfully");

        resetPassword.ValidateContent("A reset password link has been sent to you via email.");

        driver.navigate().back();

        forgotPasswordPage.clickCancelButton();
        loginPage.LogoExist();


    }
}
