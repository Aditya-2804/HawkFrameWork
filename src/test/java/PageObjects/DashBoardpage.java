package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utilities.Logs;

public class DashBoardpage extends BasicTests {

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[1]//div[1]/div[1]/p[1]")
    WebElement TimeatWorksection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[2]//div[1]/div[1]/p[1]")
    WebElement MyActionssection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[3]//div[1]/div[1]/p[1]")
    WebElement QuickLauncssection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[4]//div[1]/div[1]/p[1]")
    WebElement Buzzsection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[5]//div[1]/div[1]/p[1]")
    WebElement EmplonLeavesection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[6]//div[1]/div[1]/p[1]")
    WebElement EmplDistributionbuSubunitsection;

    @FindBy(xpath = "//div[@class=\"oxd-grid-3 orangehrm-dashboard-grid\"]/div[7]//div[1]/div[1]/p[1]")
    WebElement EmplDistributionsection;

    @FindBy(xpath = "//h6")
    WebElement PageHeaderTitle;

    @FindBy(xpath = "//span[@class=\"oxd-userdropdown-tab\"]//p")
    WebElement UserNameText;


    @FindBy(xpath = "//button[@title='Help']")
    WebElement HelpButton;

    @FindBy(linkText = "Leave")
    WebElement Leavelink;

    @FindBy(linkText = "PIM")
    WebElement PIMlink;

    @FindBy(linkText = "My Info")
    WebElement MyInfolink;

    @FindBy(linkText = "Admin")
    WebElement Adminlink;

    public void LeaveClick(){
        System.out.println("Clicking on Leave Link");
        Leavelink.click();
    }

    public void VerifyTitle(String ExpectedTitle){
        Logs.info("Verifying The Title with "+ExpectedTitle);
        Assert.assertEquals(PageHeaderTitle.getText(),ExpectedTitle);
    }

    public void VerifyMyActionssection(String ExpectedMyActionssection){
        Logs.info("Verifying The Title with "+ExpectedMyActionssection);
        Assert.assertEquals(MyActionssection.getText(),ExpectedMyActionssection);
    }

    public void VerifyQuickLauncssection(String ExpectedQuickLauncssection){
        Logs.info("Verifying The Title with "+ExpectedQuickLauncssection);
        Assert.assertEquals(QuickLauncssection.getText(),ExpectedQuickLauncssection);
    }

    public void VerifyBuzzsection(String ExpectedBuzzsection){
        Logs.info("Verifying The Title with "+ExpectedBuzzsection);
        Assert.assertEquals(Buzzsection.getText(),ExpectedBuzzsection);
    }

    public void VerifyEmplonLeavesection(String ExpectedEmplonLeavesection){
        Logs.info("Verifying The Title with "+ExpectedEmplonLeavesection);
        Assert.assertEquals(EmplonLeavesection.getText(),ExpectedEmplonLeavesection);
    }


    public void VerifyEmplDistributionbuSubunitsection(String ExpectedEmplDistributionbuSubunitsection){
        Logs.info("Verifying The Title with "+ExpectedEmplDistributionbuSubunitsection);
        Assert.assertEquals(EmplDistributionbuSubunitsection.getText(),ExpectedEmplDistributionbuSubunitsection);
    }

    public void VerifyEmplDistributionsection(String ExpectedEmplDistributionsection){
        Logs.info("Verifying The Title with "+ExpectedEmplDistributionsection);
        Assert.assertEquals(EmplDistributionsection.getText(),ExpectedEmplDistributionsection);
    }

    public void VerifyTimeatWorksection(String ExpectedTimeatWorksection){
        Logs.info("Verifying The Title with "+ExpectedTimeatWorksection);
        Assert.assertEquals(TimeatWorksection.getText(),ExpectedTimeatWorksection);
    }

    public String getUserName(){
        return UserNameText.getText();
    }

    public PIMPage PIMClick(){
        System.out.println("Clicking on PIM Link");
        PIMlink.click();
        return new PIMPage();
    }

    public void MyInfoClick(){
        System.out.println("Clicking on MyInfolink Link");
        MyInfolink.click();
    }

    public AdminPage AdminClick(){
        System.out.println("Clicking on Admin Link");
        Adminlink.click();
        return new AdminPage();
    }

    public DashBoardpage(){
        PageFactory.initElements(driver,this);
    }


}
