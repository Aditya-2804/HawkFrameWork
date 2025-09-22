package PageObjects;

import ActionsDriver.DriverActions;
import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PIMPage extends BasicTests {

    @FindBy(xpath = "//h6")
    WebElement Pagetitle;

    @FindBy(xpath = "//h5")
    WebElement PageHeader;

    @FindBy(xpath = "//label[contains(.,\"Employee Name\")]/../../div[2]//input")
    WebElement EmployeeNAmeInput;

    @FindBy(xpath = "//label[contains(.,\"Employee Id\")]/../../div[2]//input")
    WebElement EmployeeIDInput;
    @FindBy(xpath = "//button[@type=\"reset\"]")
    WebElement reseButton;
    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement SearchButton;

    @FindBy(xpath = "//button[contains(.,\"Add\")]")
    WebElement AddButton;

    @FindBy(xpath = "(//div/span)[2]")
    WebElement RowsFoundSpan;

    @FindBy(xpath = "//div[@class=\"oxd-table-body\"]/div[1]/div[1]/div[3]")
    WebElement FnameFromList;

    @FindBy(xpath = "//div[@class=\"oxd-table-body\"]/div[1]/div[1]/div[9]//button[2]")
    WebElement EditRowButton;


    public boolean ValidatePageTitle(String ExpectedTitle){
        System.out.println("Validating Page Title");
        return Pagetitle.getText().equals(ExpectedTitle);
    }

    public boolean ValidatePageHeader(String ExpectedHeader){
        System.out.println("Validating Page Header");
        return PageHeader.getText().equals(ExpectedHeader);
    }

    public void AddEmployeename(String EName){
        System.out.println("Typing Employee as "+EName);
        EmployeeNAmeInput.sendKeys(EName);
    }

    public void AddEmployeID(String EName){
        System.out.println("Typing Employee as "+EName);
        EmployeeIDInput.sendKeys(EName);
    }

    public void SearchClick(){
        System.out.println("Clicking Search");
        SearchButton.click();
    }

    public void resetButtonClick(){
        System.out.println("Clicking Cancel");
        reseButton.click();
    }

    public AddEmployeePage AddClick(){
        System.out.println("Clicking Add");
        AddButton.click();
        return new AddEmployeePage();
    }

    public void EditRowButtonClick() throws Exception{
        System.out.println("Clicking Edit Row");
        EditRowButton.click();
        DriverActions.waitforseconds(10);
    }

    public void ValidateRowsFoundText(String ActualText){
        System.out.println("Validating Rows Found");
        Assert.assertEquals(RowsFoundSpan.getText(),ActualText);

    }




    public PIMPage(){
        PageFactory.initElements(driver,this);
    }
}
