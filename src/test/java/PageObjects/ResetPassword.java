package PageObjects;

import base.BasicTests;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ResetPassword extends BasicTests {


    @FindBy(xpath = "//h6")
    WebElement Heading;

    @FindBy(xpath = "//div/p[1]/p")
    WebElement Text;

    public ResetPassword(){
        PageFactory.initElements(driver,this);
    }

    public void ValidateHeadline(String Expectedheadline){
        System.out.println("Validating the Headline");
        Assert.assertEquals(Heading.getText(),Expectedheadline);
    }

    public void ValidateContent(String Expectedheadline){
        System.out.println("Validating the Content");
        Assert.assertEquals(Text.getText(),Expectedheadline);
    }

}
