package testCases;

import ActionsDriver.DriverActions;
import PageObjects.DashBoardpage;
import PageObjects.LoginPage;
import base.BasicTests;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utilities.Logs;

public class DashBardPageCases extends BasicTests {

    LoginPage loginPage;
    DashBoardpage dashBoardpage;

    @BeforeMethod
    public void Setup() throws Exception{
        LaunchBrowser();
    }
    @AfterTest
    public void TearDown() throws Exception{
        CloseBrowser();
    }

    @Test
    public void Verifytitles() throws Exception{

        Logs.StartTestCase("DashBardPageCases");
        Logs.info("VerifyTitle ");
        loginPage = new LoginPage();
        dashBoardpage = loginPage.logIn(imputils.getUsername(), imputils.getpassword());

        DriverActions.waitforseconds(5);
        dashBoardpage.VerifyTitle("Dashboard");

        dashBoardpage.VerifyMyActionssection("My Actions");
        dashBoardpage.VerifyBuzzsection("Buzz Latest Posts");
        dashBoardpage.VerifyEmplonLeavesection("Employees on Leave Today\n");
        dashBoardpage.VerifyEmplDistributionsection("Employee Distribution by Location");
        dashBoardpage.VerifyEmplDistributionbuSubunitsection("Employee Distribution by Sub Unit");
        dashBoardpage.VerifyQuickLauncssection("Quick Launch");
        dashBoardpage.VerifyTimeatWorksection("Time at Work");
    }





}
