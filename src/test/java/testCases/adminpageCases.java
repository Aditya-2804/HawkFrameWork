package testCases;

import PageObjects.AdminPage;
import PageObjects.DashBoardpage;
import PageObjects.LoginPage;
import base.BasicTests;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class adminpageCases extends BasicTests {

    LoginPage loginPage;
    DashBoardpage dashBoardpage;
    AdminPage adminPage;

    @BeforeMethod
    public void setup() throws Exception{
        LaunchBrowser();
    }

    @AfterMethod
    public void TearDown(){
        CloseBrowser();
    }

    @Test
    public void SeachonAdminPage() throws Exception{
        loginPage = new LoginPage();
        loginPage.logIn(imputils.getUsername(), imputils.getpassword());
        Thread.sleep(5*1000);

        dashBoardpage = new DashBoardpage();
        adminPage =dashBoardpage.AdminClick();

        Thread.sleep(5*1000);
        adminPage.setUserNameSearch("admin");
        adminPage.ClickOnSearch();

        Thread.sleep(8*1000);
        adminPage.validatingRowsFoundText("(1) Record Found");
        adminPage.ValidateAdminInRow("Admin");




    }

}
