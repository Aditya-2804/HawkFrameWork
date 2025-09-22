package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import javax.xml.xpath.XPath;

public class AddUser extends BasicTests {

    @FindBy(xpath = "(//h6)[1]")
    WebElement PageTitle;

    @FindBy(xpath = "(//h6)[2]")
    WebElement AddUserlabel;

    @FindBy(xpath = "//label[contains(.,\"User Role\")]/../../div[2]")
    WebElement UserRoleInput;

    @FindBy(xpath = "//label[contains(.,\"Employee Name\")]/../../div[2]")
    WebElement EmployeeNameInput;

    @FindBy(xpath = "//label[contains(.,\"Status\")]/../../div[2]")
    WebElement StatusInput;

    @FindBy(xpath = "//label[contains(.,\"Username\")]/../../div[2]")
    WebElement UserNameInput;

    @FindBy(xpath = "//label[contains(.,\"Password\")]/../../div[2]")
    WebElement PassWordInput;

    @FindBy(xpath = "//label[contains(.,\"Confirm Password\")]/../../div[2]")
    WebElement ConfirmPassWordInput;

    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement SaveButtonClick;




    public AddUser(){
        PageFactory.initElements(driver,this);
    }

}
