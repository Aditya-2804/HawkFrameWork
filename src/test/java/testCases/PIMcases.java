package testCases;

import ActionsDriver.DriverActions;
import PageObjects.AddEmployeePage;
import PageObjects.DashBoardpage;
import PageObjects.LoginPage;
import PageObjects.PIMPage;
import base.BasicTests;
import org.apache.commons.logging.Log;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import utilities.Logs;


public class PIMcases extends BasicTests {

    LoginPage loginPage;
    DashBoardpage dashBoardpage;

    PIMPage pimPage;

    AddEmployeePage addEmployeePage;

    String Fname="Adi";
    String Mname="Adi15";
    String Lname="N";
    String EmployeeID="1909";




    @BeforeMethod
    public void Setup() throws Exception{
        LaunchBrowser();
    }

    @AfterTest
    public void TearDown() throws Exception{
        CloseBrowser();
    }



    @Test
    public void CreateEmployee() throws Exception{

        Logs.StartTestCase("CreatePIMEmployee");
        DriverActions.waitforseconds(5);
         loginPage = new LoginPage();
         Logs.info("Logging in Using Admin Credentials");
        dashBoardpage =loginPage.logIn(imputils.getUsername(), imputils.getpassword());

        DriverActions.waitforseconds(5);
        pimPage = dashBoardpage.PIMClick();
        Logs.info("naviagating to the PIM page");
        DriverActions.waitforseconds(5);
        addEmployeePage = pimPage.AddClick();
        Logs.Warn("Adding Employee");
        DriverActions.waitforseconds(5);
        addEmployeePage.ValidatePageTitle("PIM");
        addEmployeePage.ValidatePageHeader("Add Employee");

        addEmployeePage.setFirstNameInput(Fname);
        addEmployeePage.setMiddleNameInput(Mname);
        addEmployeePage.setLastNameInput(Lname);
        addEmployeePage.setIDInput(EmployeeID);
        DriverActions.waitforseconds(5);
        EmployeeID=addEmployeePage.GetIDInput();

        Logs.Error("The Employee ID gettext is returming: "+EmployeeID);
        System.out.println("Getting Employee ID after setting: "+EmployeeID);
        addEmployeePage.ClickSave();
        Logs.fatal("Employee id is Blank");
    }



    @Test(dependsOnMethods={"CreateEmployee"})
    public void SearchtheUser() throws Exception{
        Logger logger = Logger.getLogger(Log.class.getClass());
        DriverActions.waitforseconds(5);
        pimPage =dashBoardpage.PIMClick();
        DriverActions.waitforseconds(5);

        pimPage.ValidatePageTitle("PIM");
        pimPage.ValidatePageHeader("");

        pimPage.AddEmployeename(Fname);

        System.out.println("Employee ID: "+EmployeeID);
        pimPage.AddEmployeID(EmployeeID);
        pimPage.SearchClick();

        DriverActions.waitforseconds(3);
//        pimPage.ValidateRowsFoundText("(1) Record Found");

    }


}
