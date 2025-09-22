package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage extends BasicTests {

    @FindBy(xpath = "(//h6)[1]")
    WebElement Pagetitle;

    @FindBy(xpath = "(//h6)[2]")
    WebElement PageHeader;

    @FindBy(xpath = "//input[@name=\"firstName\"]")
    WebElement FirstNameInput;
    @FindBy(xpath = "//input[@name=\"middleName\"]")
    WebElement MiddleNameInput;
    @FindBy(xpath = "//input[@name=\"lastName\"]")
    WebElement LastNameInput;

    @FindBy(xpath = "//label[contains(.,\"Employee Id\")]/../../div[2]/input")
    WebElement EmployeeIDInput;

    @FindBy(xpath = "//label[contains(.,\"Employee Id\")]/../../div[2]")
    WebElement EmployeeIDInputDiv;

    @FindBy(xpath = "//a[contains(.,\"Employee List\")]")
    WebElement EmployeeList;

    @FindBy(xpath = "//button[contains(.,\" Cancel \")]")
    WebElement CancelButton;
    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement SaveButton;

    @FindBy(linkText = "PIM")
    WebElement PIMLink;

    public boolean ValidatePageTitle(String ExpectedTitle){
        System.out.println("Validating Page Title");
        return Pagetitle.getText().equals(ExpectedTitle);
    }

    public boolean ValidatePageHeader(String ExpectedHeader){
        System.out.println("Validating Page Header");
        return PageHeader.getText().equals(ExpectedHeader);
    }

    public void setFirstNameInput(String Fname){
        FirstNameInput.clear();
        FirstNameInput.sendKeys("");
        FirstNameInput.sendKeys(Fname);
        System.out.println("Set Fname to "+Fname);
    }

    public void setMiddleNameInput(String Mname){
        MiddleNameInput.clear();
        FirstNameInput.sendKeys("");
        MiddleNameInput.sendKeys(Mname);
        System.out.println("Set Mname to "+Mname);

    }

    public void setLastNameInput(String Lname){
        LastNameInput.clear();
        FirstNameInput.sendKeys("");
        LastNameInput.sendKeys(Lname);
        System.out.println("Set Lname to "+Lname);
    }

    public void setIDInput(String Id){
        EmployeeIDInput.clear();
        FirstNameInput.sendKeys("");
        EmployeeIDInput.sendKeys(Id);
        System.out.println("Set Id to "+Id);
    }
    public String GetIDInput(){
        System.out.println("GetText EmplID: "+EmployeeIDInput.getText());
        return  EmployeeIDInputDiv.getText();
    }

    public AddEmployeePage(){
        PageFactory.initElements(driver,this);
    }

    public PIMPage ClickSave(){
        SaveButton.click();
        System.out.println("Clicked on Save");
        return new PIMPage();
    }

    public void Cancelclick(){
        CancelButton.click();
    }

    public void EmployeeListClick(){
        EmployeeList.click();
    }

    public void PIMLInkClick(){
        PIMLink.click();
    }
}
