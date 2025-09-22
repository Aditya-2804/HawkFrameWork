package testCases;

import PageObjects.ForgotPasswordPage;
import PageObjects.LoginPage;
import base.BasicTests;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.Imputils;
import utilities.Logs;

public class Orangelogin extends BasicTests {
    LoginPage loginPage;
    Imputils imputils=new Imputils();

    @BeforeMethod
    public void Setup() throws Exception{
        LaunchBrowser();
    }
    @AfterTest
    public void TearDown(){
        CloseBrowser();
    }

    @Test
    public void VerifyLoginPageLogo() throws Exception{

        Logs.StartTestCase("VerifyLoginPageLogo");
        Thread.sleep(8*1000);
        loginPage = new LoginPage();
        loginPage.LogoExist();
        Logs.EndTestCase("VerifyLoginPageLogo");
    }

    @Test(dependsOnMethods={"VerifyLoginPageLogo"})
    public void SignIn() throws Exception{

        Logs.StartTestCase("SignIn");
        Thread.sleep(5*1000);
        loginPage.setUserNameInput(imputils.getUsername());
        loginPage.setPasswordInput(imputils.getpassword());

        Thread.sleep(8*1000);
        driver.navigate().back();
        loginPage.ClickOnLogin();
        Thread.sleep(5*1000);
        Logs.EndTestCase("SignIn");
    }

    @Test(dependsOnMethods={"VerifyLoginPageLogo"})
    public void ForgotPassword() throws Exception{
        Logs.StartTestCase("ForgotPassword");
        Thread.sleep(8*1000);
        ForgotPasswordPage forgotPasswordPage = loginPage.ClickOnforgotPassword();

        Thread.sleep(8*1000);

        forgotPasswordPage.ValidateHeading("Reset Password");
        forgotPasswordPage.ValidateUsernamelabel("Username");

        forgotPasswordPage.setUserNameInput("admin");

        forgotPasswordPage.clickResetPasswordButtonButton();

        Thread.sleep(8*1000);
        Logs.EndTestCase("ForgotPassword");
    }


}
