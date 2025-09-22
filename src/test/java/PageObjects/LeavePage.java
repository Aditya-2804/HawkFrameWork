package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage extends BasicTests {

    @FindBy(xpath="//h6")
    WebElement LeavePageTitle;

    @FindBy(xpath="//button[@type=\"submit\"]")
    WebElement LeavePageSerachButton;

    @FindBy(linkText = "Leave List")
    WebElement LeaveList;

    @FindBy(xpath="//h5")
    WebElement LeavePageLabel;

    @FindBy(xpath="(//input[@placeholder=\"yyyy-mm-dd\"])[1]")
    WebElement FromDateInput;

    @FindBy(xpath="(//input[@placeholder=\"yyyy-mm-dd\"])[2]")
    WebElement TillDateInput;

    @FindBy(xpath="(//div[@tabindex=\"0\"])[1]")
    WebElement LeaveStatus;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement SearchButton;


    public void setFromDateInput(String fromDateInput) {
        System.out.println("Setting From Date");
        FromDateInput.sendKeys(fromDateInput);
    }

    public void setTillDateInput(String fromDateInput) {
        System.out.println("Setting Till Date");
        TillDateInput.sendKeys(fromDateInput);
    }

    public void SearchClick(){
        System.out.println("Searching");
        SearchButton.click();
    }

    public LeavePage(){
        PageFactory.initElements(driver,this);
    }
}
