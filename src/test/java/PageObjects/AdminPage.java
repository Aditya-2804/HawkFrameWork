package PageObjects;

import base.BasicTests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class AdminPage extends BasicTests {

    @FindBy(xpath = "//label[contains(.,\"Username\")]/../../div[2]/input")
    WebElement UserNameSearch;

    @FindBy(xpath = "//button[@type=\"submit\"]")
    WebElement SearchButton;

    @FindBy(xpath = "//button[contains(.,\" Add \")]")
    WebElement AddButton;

    @FindBy(xpath = "(//div/span)[2]")
    WebElement RowsFoundText;

    @FindBy(xpath = "//div[@class=\"oxd-table-card\"]/div[1]/div[2]")
    WebElement AdminUserName;


    public List<WebElement> getAllRows(){
        return driver.findElements(By.xpath("//div[@class=\"oxd-table-card\"]/div"));
    }

    public void setUserNameSearch(String username) {
        UserNameSearch.sendKeys(username);
        System.out.println("input username: "+username);
    }

    public void ClickOnSearch(){
        SearchButton.click();
        System.out.println("Searching");
    }

    public void validatingRowsFoundText(String expectedtext) throws Exception{
        if (RowsFoundText.isDisplayed()){
            Assert.assertEquals(expectedtext,"(1) Record Found");
        }else {
            System.out.println("Rows Found Text is not displayed");        }
    }

    public void getUsernameFromRows(){

    }

    public void ValidateAdminInRow(String text){
        Assert.assertEquals(AdminUserName.getText(),text);
    }

    public void LookForUserNameFromRows(String UserName){
        List<WebElement> totalRows = getAllRows();
        for (int i=0; i<totalRows.size(); i++){
            WebElement UserNameEle = driver.findElement(By.xpath("//div[@class=\\\"oxd-table-card\\\"]/div["+i+"]/div[2]\""));
            String ActualUserName= UserNameEle.getText();
            System.out.println("UserName: "+ActualUserName);
            if (ActualUserName.equals(UserName)){
                System.out.println("User Found at row Number: "+i);
            }
        }
    }

    public AdminPage(){
        PageFactory.initElements(driver,this);
    }




}
